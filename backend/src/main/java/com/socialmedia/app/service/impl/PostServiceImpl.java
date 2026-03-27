package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.post.PostCreateRequest;
import com.socialmedia.app.dto.post.PostResponse;
import com.socialmedia.app.entity.NotificationType;
import com.socialmedia.app.entity.Post;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.exception.BadRequestException;
import com.socialmedia.app.exception.ResourceNotFoundException;
import com.socialmedia.app.repository.FollowRepository;
import com.socialmedia.app.repository.PostRepository;
import com.socialmedia.app.service.FileStorageService;
import com.socialmedia.app.service.NotificationService;
import com.socialmedia.app.service.PostService;
import com.socialmedia.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final FollowRepository followRepository;
    private final FileStorageService fileStorageService;
    private final UserService userService;
    private final NotificationService notificationService;
    private final PostMapper postMapper;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public PostResponse createPost(PostCreateRequest request, MultipartFile image) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        Post post = postRepository.save(Post.builder()
                .user(currentUser)
                .caption(request.getCaption())
                .imageUrl(fileStorageService.store(image, "posts"))
                .build());
        return postMapper.toResponse(post, currentUser, userMapper);
    }

    @Override
    public Page<PostResponse> getFeed(int page, int size) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        List<User> feedUsers = new ArrayList<>(new LinkedHashSet<>(followRepository.findByFollower(currentUser).stream()
                .map(Follow -> Follow.getFollowing())
                .toList()));
        feedUsers.add(currentUser);

        Page<Post> posts = postRepository.findFeedPosts(feedUsers, PageRequest.of(page, size));
        List<PostResponse> response = posts.stream()
                .map(post -> postMapper.toResponse(post, currentUser, userMapper))
                .toList();
        return new PageImpl<>(response, posts.getPageable(), posts.getTotalElements());
    }

    @Override
    public List<PostResponse> getUserPosts(Long userId) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        User user = userService.findById(userId);
        return postRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(post -> postMapper.toResponse(post, currentUser, userMapper))
                .toList();
    }

    @Override
    @Transactional
    public PostResponse likePost(Long postId) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        Post post = getPost(postId);
        boolean added = post.getLikedBy().add(currentUser);
        if (!added) {
            throw new BadRequestException("Post already liked");
        }

        if (!post.getUser().getId().equals(currentUser.getId())) {
            notificationService.createNotification(
                    post.getUser(),
                    currentUser,
                    NotificationType.LIKE,
                    currentUser.getUsername() + " liked your post",
                    post.getId()
            );
        }
        return postMapper.toResponse(postRepository.save(post), currentUser, userMapper);
    }

    @Override
    @Transactional
    public PostResponse unlikePost(Long postId) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        Post post = getPost(postId);
        boolean removed = post.getLikedBy().removeIf(user -> user.getId().equals(currentUser.getId()));
        if (!removed) {
            throw new BadRequestException("Post is not liked yet");
        }
        return postMapper.toResponse(postRepository.save(post), currentUser, userMapper);
    }

    @Override
    @Transactional
    public void deletePost(Long postId) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        Post post = getPost(postId);
        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new BadRequestException("You can only delete your own posts");
        }
        postRepository.delete(post);
    }

    private Post getPost(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
    }
}
