package com.socialmedia.app.service;

import com.socialmedia.app.dto.comment.CommentCreateRequest;
import com.socialmedia.app.dto.comment.CommentResponse;

public interface CommentService {

    CommentResponse addComment(Long postId, CommentCreateRequest request);

    void deleteComment(Long commentId);
}
