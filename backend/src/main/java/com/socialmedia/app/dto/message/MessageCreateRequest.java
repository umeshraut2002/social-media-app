package com.socialmedia.app.dto.message;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageCreateRequest {

    @NotNull
    private Long receiverId;

    @NotBlank
    @Size(max = 1000)
    private String content;
}
