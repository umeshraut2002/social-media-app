package com.socialmedia.app.dto.message;

import com.socialmedia.app.dto.user.UserSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class MessageResponse {

    private final Long id;
    private final String content;
    private final UserSummaryResponse sender;
    private final UserSummaryResponse receiver;
    private final LocalDateTime createdAt;
}
