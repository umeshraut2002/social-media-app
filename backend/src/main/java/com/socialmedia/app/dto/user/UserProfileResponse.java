package com.socialmedia.app.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class UserProfileResponse {

    private final Long id;
    private final String username;
    private final String email;
    private final String fullName;
    private final String bio;
    private final String profilePictureUrl;
    private final long followersCount;
    private final long followingCount;
    private final boolean following;
    private final List<UserSummaryResponse> followers;
    private final List<UserSummaryResponse> followingUsers;
}
