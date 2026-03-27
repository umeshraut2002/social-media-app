package com.socialmedia.app.dto.comment;

import com.socialmedia.app.dto.user.UserSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class CommentResponse {

    private final Long id;
    private final String content;
    private final UserSummaryResponse user;
    private final LocalDateTime createdAt;
}
