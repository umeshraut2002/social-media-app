package com.socialmedia.app.controller;

import com.socialmedia.app.dto.user.UpdateProfileRequest;
import com.socialmedia.app.dto.user.UserProfileResponse;
import com.socialmedia.app.dto.user.UserSummaryResponse;
import com.socialmedia.app.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserProfileResponse getCurrentProfile() {
        return userService.getCurrentProfile();
    }

    @GetMapping("/{userId}")
    public UserProfileResponse getProfile(@PathVariable Long userId) {
        return userService.getProfile(userId);
    }

    @PutMapping(value = "/me", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public UserProfileResponse updateProfile(@Valid @ModelAttribute UpdateProfileRequest request,
                                             @RequestParam(value = "profilePicture", required = false) MultipartFile profilePicture) {
        return userService.updateProfile(request, profilePicture);
    }

    @PostMapping("/{userId}/follow")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void follow(@PathVariable Long userId) {
        userService.followUser(userId);
    }

    @PostMapping("/{userId}/unfollow")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unfollow(@PathVariable Long userId) {
        userService.unfollowUser(userId);
    }

    @GetMapping("/search")
    public List<UserSummaryResponse> searchUsers(@RequestParam(defaultValue = "") String query) {
        return userService.searchUsers(query);
    }
}
