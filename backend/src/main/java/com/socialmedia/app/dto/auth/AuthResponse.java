package com.socialmedia.app.dto.auth;

import com.socialmedia.app.dto.user.UserProfileResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class AuthResponse {

    private final String token;
    private final UserProfileResponse user;
}
