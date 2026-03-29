package com.example.tasktrackerapi.service;

import com.example.tasktrackerapi.annotation.Monitored;
import com.example.tasktrackerapi.entity.User;
import com.example.tasktrackerapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Monitored(value = "Find user by ID", threshold = 500)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    @Transactional
    @Monitored(value = "Create user", threshold = 1000)
    public User create(User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }

        return userRepository.save(user);
    }

    @Transactional
    @Monitored(value = "Update user", threshold = 1000)
    public User update(Long id, User updatedUser) {
        User user = findById(id);

        user.setUsername(updatedUser.getUsername());
        user.setEmail(updatedUser.getEmail());
        if (updatedUser.getPassword() != null) {
            user.setPassword(updatedUser.getPassword());
        }

        return userRepository.save(user);
    }


    @Transactional
//    @Secured(role = "ADMIN")
    public void delete(Long id) {
        User user = findById(id);
        userRepository.delete(user);
    }

}
