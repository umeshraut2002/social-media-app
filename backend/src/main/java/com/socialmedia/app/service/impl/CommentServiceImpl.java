package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.comment.CommentCreateRequest;
import com.socialmedia.app.dto.comment.CommentResponse;
import com.socialmedia.app.entity.Comment;
import com.socialmedia.app.entity.NotificationType;
import com.socialmedia.app.entity.Post;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.exception.BadRequestException;
import com.socialmedia.app.exception.ResourceNotFoundException;
import com.socialmedia.app.repository.CommentRepository;
import com.socialmedia.app.repository.PostRepository;
import com.socialmedia.app.service.CommentService;
import com.socialmedia.app.service.NotificationService;
import com.socialmedia.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserService userService;
    private final NotificationService notificationService;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public CommentResponse addComment(Long postId, CommentCreateRequest request) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        Comment comment = commentRepository.save(Comment.builder()
                .post(post)
                .user(currentUser)
                .content(request.getContent())
                .build());

        if (!post.getUser().getId().equals(currentUser.getId())) {
            notificationService.createNotification(
                    post.getUser(),
                    currentUser,
                    NotificationType.COMMENT,
                    currentUser.getUsername() + " commented on your post",
                    post.getId()
            );
        }

        return CommentResponse.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .user(userMapper.toSummary(currentUser))
                .createdAt(comment.getCreatedAt())
                .build();
    }

    @Override
    @Transactional
    public void deleteComment(Long commentId) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        if (!comment.getUser().getId().equals(currentUser.getId())
                && !comment.getPost().getUser().getId().equals(currentUser.getId())) {
            throw new BadRequestException("You are not allowed to delete this comment");
        }
        commentRepository.delete(comment);
    }
}
