package com.socialmedia.app.dto.message;

import com.socialmedia.app.dto.user.UserSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class ConversationResponse {

    private final UserSummaryResponse participant;
    private final List<MessageResponse> messages;
}
