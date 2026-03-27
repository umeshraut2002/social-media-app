package com.socialmedia.app.service;

import com.socialmedia.app.dto.user.UpdateProfileRequest;
import com.socialmedia.app.dto.user.UserProfileResponse;
import com.socialmedia.app.dto.user.UserSummaryResponse;
import com.socialmedia.app.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserService {

    User findById(Long id);

    User getCurrentUser();

    UserProfileResponse getCurrentProfile();

    UserProfileResponse getProfile(Long userId);

    UserProfileResponse updateProfile(UpdateProfileRequest request, MultipartFile profilePicture);

    void followUser(Long targetUserId);

    void unfollowUser(Long targetUserId);

    List<UserSummaryResponse> searchUsers(String query);
}
