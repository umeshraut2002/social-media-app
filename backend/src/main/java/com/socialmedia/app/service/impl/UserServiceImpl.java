package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.user.UpdateProfileRequest;
import com.socialmedia.app.dto.user.UserProfileResponse;
import com.socialmedia.app.dto.user.UserSummaryResponse;
import com.socialmedia.app.entity.Follow;
import com.socialmedia.app.entity.NotificationType;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.exception.BadRequestException;
import com.socialmedia.app.exception.ResourceNotFoundException;
import com.socialmedia.app.repository.FollowRepository;
import com.socialmedia.app.repository.UserRepository;
import com.socialmedia.app.security.CustomUserDetails;
import com.socialmedia.app.service.FileStorageService;
import com.socialmedia.app.service.NotificationService;
import com.socialmedia.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final FollowRepository followRepository;
    private final FileStorageService fileStorageService;
    private final NotificationService notificationService;
    private final UserMapper userMapper;

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    public User getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof CustomUserDetails customUserDetails) {
            return customUserDetails.getUser();
        }
        throw new BadRequestException("Authenticated user not found");
    }

    @Override
    public UserProfileResponse getCurrentProfile() {
        User currentUser = findById(getCurrentUser().getId());
        return userMapper.toProfile(currentUser, currentUser);
    }

    @Override
    public UserProfileResponse getProfile(Long userId) {
        User currentUser = findById(getCurrentUser().getId());
        User target = findById(userId);
        return userMapper.toProfile(target, currentUser);
    }

    @Override
    @Transactional
    public UserProfileResponse updateProfile(UpdateProfileRequest request, MultipartFile profilePicture) {
        User currentUser = findById(getCurrentUser().getId());
        currentUser.setFullName(request.getFullName());
        currentUser.setBio(request.getBio());

        if (profilePicture != null && !profilePicture.isEmpty()) {
            currentUser.setProfilePictureUrl(fileStorageService.store(profilePicture, "profiles"));
        }

        return userMapper.toProfile(userRepository.save(currentUser), currentUser);
    }

    @Override
    @Transactional
    public void followUser(Long targetUserId) {
        User currentUser = findById(getCurrentUser().getId());
        User targetUser = findById(targetUserId);
        if (currentUser.getId().equals(targetUser.getId())) {
            throw new BadRequestException("You cannot follow yourself");
        }
        if (followRepository.existsByFollowerAndFollowing(currentUser, targetUser)) {
            throw new BadRequestException("You are already following this user");
        }

        followRepository.save(Follow.builder()
                .follower(currentUser)
                .following(targetUser)
                .build());

        notificationService.createNotification(
                targetUser,
                currentUser,
                NotificationType.FOLLOW,
                currentUser.getUsername() + " started following you",
                currentUser.getId()
        );
    }

    @Override
    @Transactional
    public void unfollowUser(Long targetUserId) {
        User currentUser = findById(getCurrentUser().getId());
        User targetUser = findById(targetUserId);
        Follow follow = followRepository.findByFollowerAndFollowing(currentUser, targetUser)
                .orElseThrow(() -> new BadRequestException("You are not following this user"));
        followRepository.delete(follow);
    }

    @Override
    public List<UserSummaryResponse> searchUsers(String query) {
        return userRepository.findTop20ByUsernameContainingIgnoreCaseOrFullNameContainingIgnoreCase(query, query).stream()
                .map(userMapper::toSummary)
                .toList();
    }
}
