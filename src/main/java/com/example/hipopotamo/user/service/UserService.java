package com.example.hipopotamo.user.service;

import com.example.hipopotamo.user.dto.PatchUserProfileRequest;
import com.example.hipopotamo.user.dto.UserProfileResponse;
import com.example.hipopotamo.user.model.User;
import com.example.hipopotamo.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public UserProfileResponse getProfile(User user) {
        log.debug("Obteniendo perfil para usuario: {}", user.getEmail());
        return UserProfileResponse.fromUser(user);
    }


} 