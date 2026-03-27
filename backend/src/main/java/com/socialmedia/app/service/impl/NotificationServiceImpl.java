package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.notification.NotificationResponse;
import com.socialmedia.app.entity.Notification;
import com.socialmedia.app.entity.NotificationType;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.exception.ResourceNotFoundException;
import com.socialmedia.app.repository.NotificationRepository;
import com.socialmedia.app.service.NotificationService;
import com.socialmedia.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserService userService;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public void createNotification(User recipient, User actor, NotificationType type, String message, Long referenceId) {
        notificationRepository.save(Notification.builder()
                .recipient(recipient)
                .actor(actor)
                .type(type)
                .message(message)
                .referenceId(referenceId)
                .isRead(false)
                .build());
    }

    @Override
    public List<NotificationResponse> getNotifications() {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        return notificationRepository.findByRecipientOrderByCreatedAtDesc(currentUser).stream()
                .map(notification -> NotificationResponse.builder()
                        .id(notification.getId())
                        .type(notification.getType())
                        .message(notification.getMessage())
                        .referenceId(notification.getReferenceId())
                        .read(notification.isRead())
                        .actor(notification.getActor() != null ? userMapper.toSummary(notification.getActor()) : null)
                        .createdAt(notification.getCreatedAt())
                        .build())
                .toList();
    }

    @Override
    @Transactional
    public void markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found"));
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        if (!notification.getRecipient().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Notification not found");
        }
        notification.setRead(true);
        notificationRepository.save(notification);
    }
}
