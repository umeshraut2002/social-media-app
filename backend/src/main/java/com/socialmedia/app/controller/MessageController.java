package com.socialmedia.app.controller;

import com.socialmedia.app.dto.message.ConversationResponse;
import com.socialmedia.app.dto.message.MessageCreateRequest;
import com.socialmedia.app.dto.message.MessageResponse;
import com.socialmedia.app.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MessageResponse sendMessage(@Valid @RequestBody MessageCreateRequest request) {
        return messageService.sendMessage(request);
    }

    @GetMapping
    public List<ConversationResponse> getInbox() {
        return messageService.getInbox();
    }

    @GetMapping("/{userId}")
    public ConversationResponse getConversation(@PathVariable Long userId) {
        return messageService.getConversation(userId);
    }
}
