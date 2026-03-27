package com.socialmedia.app.service;

import com.socialmedia.app.dto.post.PostCreateRequest;
import com.socialmedia.app.dto.post.PostResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PostService {

    PostResponse createPost(PostCreateRequest request, MultipartFile image);

    Page<PostResponse> getFeed(int page, int size);

    List<PostResponse> getUserPosts(Long userId);

    PostResponse likePost(Long postId);

    PostResponse unlikePost(Long postId);

    void deletePost(Long postId);
}
