package com.socialmedia.app.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class UserSummaryResponse {

    private final Long id;
    private final String username;
    private final String fullName;
    private final String bio;
    private final String profilePictureUrl;
}
