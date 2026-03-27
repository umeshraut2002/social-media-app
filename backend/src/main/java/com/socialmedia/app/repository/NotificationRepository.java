package com.socialmedia.app.repository;

import com.socialmedia.app.entity.Notification;
import com.socialmedia.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByRecipientOrderByCreatedAtDesc(User recipient);
}
