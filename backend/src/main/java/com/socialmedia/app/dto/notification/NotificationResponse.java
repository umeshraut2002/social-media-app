package com.socialmedia.app.dto.notification;

import com.socialmedia.app.dto.user.UserSummaryResponse;
import com.socialmedia.app.entity.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class NotificationResponse {

    private final Long id;
    private final NotificationType type;
    private final String message;
    private final Long referenceId;
    private final boolean read;
    private final UserSummaryResponse actor;
    private final LocalDateTime createdAt;
}
