package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.message.ConversationResponse;
import com.socialmedia.app.dto.message.MessageCreateRequest;
import com.socialmedia.app.dto.message.MessageResponse;
import com.socialmedia.app.entity.Message;
import com.socialmedia.app.entity.NotificationType;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.repository.MessageRepository;
import com.socialmedia.app.service.MessageService;
import com.socialmedia.app.service.NotificationService;
import com.socialmedia.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final UserService userService;
    private final NotificationService notificationService;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public MessageResponse sendMessage(MessageCreateRequest request) {
        User sender = userService.findById(userService.getCurrentUser().getId());
        User receiver = userService.findById(request.getReceiverId());

        Message message = messageRepository.save(Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(request.getContent())
                .build());

        notificationService.createNotification(
                receiver,
                sender,
                NotificationType.MESSAGE,
                sender.getUsername() + " sent you a message",
                message.getId()
        );

        return toResponse(message);
    }

    @Override
    public List<ConversationResponse> getInbox() {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        return messageRepository.findConversationParticipants(currentUser).stream()
                .map(user -> getConversation(user.getId()))
                .toList();
    }

    @Override
    public ConversationResponse getConversation(Long userId) {
        User currentUser = userService.findById(userService.getCurrentUser().getId());
        User other = userService.findById(userId);
        List<MessageResponse> messages = messageRepository.findConversation(currentUser, other).stream()
                .map(this::toResponse)
                .toList();

        return ConversationResponse.builder()
                .participant(userMapper.toSummary(other))
                .messages(messages)
                .build();
    }

    private MessageResponse toResponse(Message message) {
        return MessageResponse.builder()
                .id(message.getId())
                .content(message.getContent())
                .sender(userMapper.toSummary(message.getSender()))
                .receiver(userMapper.toSummary(message.getReceiver()))
                .createdAt(message.getCreatedAt())
                .build();
    }
}
