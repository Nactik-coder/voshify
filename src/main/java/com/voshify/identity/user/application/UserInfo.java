package com.voshify.identity.user.application;

import java.time.LocalDate;

public record UserInfo(
        Long id,
        String name,
        String phone,
        String email,
        String address,
        String gender,
        LocalDate dateOfBirth
) {
}
