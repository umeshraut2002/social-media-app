package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.comment.CommentResponse;
import com.socialmedia.app.dto.post.PostResponse;
import com.socialmedia.app.entity.Comment;
import com.socialmedia.app.entity.Post;
import com.socialmedia.app.entity.User;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class PostMapper {

    public PostResponse toResponse(Post post, User currentUser, UserMapper userMapper) {
        List<CommentResponse> comments = post.getComments().stream()
                .sorted(Comparator.comparing(Comment::getCreatedAt))
                .map(comment -> CommentResponse.builder()
                        .id(comment.getId())
                        .content(comment.getContent())
                        .user(userMapper.toSummary(comment.getUser()))
                        .createdAt(comment.getCreatedAt())
                        .build())
                .toList();

        return PostResponse.builder()
                .id(post.getId())
                .imageUrl(post.getImageUrl())
                .caption(post.getCaption())
                .user(userMapper.toSummary(post.getUser()))
                .likesCount(post.getLikedBy().size())
                .liked(post.getLikedBy().stream().anyMatch(user -> user.getId().equals(currentUser.getId())))
                .comments(comments)
                .createdAt(post.getCreatedAt())
                .build();
    }
}
