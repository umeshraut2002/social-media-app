package com.socialmedia.app.service;

import com.socialmedia.app.dto.notification.NotificationResponse;
import com.socialmedia.app.entity.NotificationType;
import com.socialmedia.app.entity.User;

import java.util.List;

public interface NotificationService {

    void createNotification(User recipient, User actor, NotificationType type, String message, Long referenceId);

    List<NotificationResponse> getNotifications();

    void markAsRead(Long notificationId);
}
