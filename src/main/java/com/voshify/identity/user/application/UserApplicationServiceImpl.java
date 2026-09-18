package com.voshify.identity.user.application;

import com.voshify.identity.user.database.posgress.entity.User;
import com.voshify.identity.user.database.posgress.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserApplicationServiceImpl implements UserApplicationService {
    private final UserRepository userRepository;

    @Override
    public UserInfo getUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        return new UserInfo(
                user.getId(),
                user.getName(),
                user.getPhone(),
                user.getEmail(),
                user.getAddress(),
                user.getGender(),
                user.getDateOfBirth()
        );
    }
}
