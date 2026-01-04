package com.oauth.authbackend.service;

import com.oauth.authbackend.model.User;

public interface UserService {
    User save(User user);

    User update(User user);

    User findById(Long id);

    User findByEmail(String email);

    User findByEmail(String email, boolean throwException);

    User create(String name, String email, String password);

    boolean existsByEmail(String email);
}