package com.oauth.authbackend.service.impl;

import com.oauth.authbackend.enums.AuthProvider;
import com.oauth.authbackend.exception.ConflictException;
import com.oauth.authbackend.model.User;
import com.oauth.authbackend.repository.UserRepo;
import com.oauth.authbackend.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepo repo;

    @Override
    public User save(User user) {
        if (user.getId() != null) {
            throw new RuntimeException("User id must be null");
        }

        return repo.save(user);
    }

    @Override
    public User update(User user) {
        if (user.getId() == null) {
            throw new RuntimeException("User id must not be null");
        }

        return repo.save(user);
    }

    @Override
    public User findById(Long id) {
        return null;
    }

    @Override
    public User findByEmail(String email) {
        return findByEmail(email, false);
    }

    @Override
    public User findByEmail(String email, boolean throwException) {
        Optional<User> user = repo.findByEmail(email);

        if (user.isEmpty()) {
            if (throwException) throw new EntityNotFoundException("User not found");
            return null;
        }

        return user.get();
    }

    @Override
    public User create(String name, String email, String password) {
        User user = findByEmail(email);

        if (user != null) {
            if (user.isEnabled()) throw new ConflictException("User already exists");

            user.setName(name);
            user.setPassword(password);

            return this.update(user);
        }

        return save(new User(name, email, password, AuthProvider.NONE));
    }

    @Override
    public boolean existsByEmail(String email) {
        return repo.existsByEmail(email);
    }
}