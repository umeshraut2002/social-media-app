package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.user.UserProfileResponse;
import com.socialmedia.app.dto.user.UserSummaryResponse;
import com.socialmedia.app.entity.Follow;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.repository.FollowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final FollowRepository followRepository;

    public UserSummaryResponse toSummary(User user) {
        return UserSummaryResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .bio(user.getBio())
                .profilePictureUrl(user.getProfilePictureUrl())
                .build();
    }

    public UserProfileResponse toProfile(User user, User currentUser) {
        List<UserSummaryResponse> followers = followRepository.findByFollowing(user).stream()
                .map(Follow::getFollower)
                .map(this::toSummary)
                .toList();
        List<UserSummaryResponse> followingUsers = followRepository.findByFollower(user).stream()
                .map(Follow::getFollowing)
                .map(this::toSummary)
                .toList();

        return UserProfileResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .bio(user.getBio())
                .profilePictureUrl(user.getProfilePictureUrl())
                .followersCount(followRepository.countByFollowing(user))
                .followingCount(followRepository.countByFollower(user))
                .following(currentUser != null && !user.getId().equals(currentUser.getId())
                        && followRepository.existsByFollowerAndFollowing(currentUser, user))
                .followers(followers)
                .followingUsers(followingUsers)
                .build();
    }
}
