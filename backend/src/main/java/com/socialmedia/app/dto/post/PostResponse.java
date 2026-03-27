package com.socialmedia.app.dto.post;

import com.socialmedia.app.dto.comment.CommentResponse;
import com.socialmedia.app.dto.user.UserSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class PostResponse {

    private final Long id;
    private final String imageUrl;
    private final String caption;
    private final UserSummaryResponse user;
    private final int likesCount;
    private final boolean liked;
    private final List<CommentResponse> comments;
    private final LocalDateTime createdAt;
}
