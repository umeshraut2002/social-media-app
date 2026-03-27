package com.socialmedia.app.service;

import com.socialmedia.app.dto.message.ConversationResponse;
import com.socialmedia.app.dto.message.MessageCreateRequest;
import com.socialmedia.app.dto.message.MessageResponse;

import java.util.List;

public interface MessageService {

    MessageResponse sendMessage(MessageCreateRequest request);

    List<ConversationResponse> getInbox();

    ConversationResponse getConversation(Long userId);
}
