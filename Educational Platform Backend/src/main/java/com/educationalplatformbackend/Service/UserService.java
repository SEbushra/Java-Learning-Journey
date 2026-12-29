package com.educationalplatformbackend.Service;

import java.util.Optional;

import com.educationalplatformbackend.Model.User;
import com.educationalplatformbackend.Repository.UserRepository;
import com.educationalplatformbackend.Security.PasswordHasher;

public class UserService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordHasher = new PasswordHasher();
    }

    public User registerUser(String fullName, String email, String password) {

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists.");
        }

        String hashedPassword = passwordHasher.hashPassword(password);

        User user = new User(fullName, email, hashedPassword);

        userRepository.save(user);

        return user;
    }

    public User loginUser(String email, String password) {

        Optional<User> result = userRepository.findUserByEmail(email);

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Invalid email or password.");
        }

        User user = result.get();

        if (!passwordHasher.verifyPassword(password, user.getHashedPassword())) {
            throw new IllegalArgumentException("Invalid email or password.");
        }

        return user;
    }

    public User updateProfile(User user, String email, String name) {

        if (userRepository.existsByEmailAndIdNot(email, user.getId())) {
            throw new IllegalArgumentException("Email already exists.");
        }

        user.setEmail(email);
        user.setFullName(name);

        userRepository.update(user);

        return user;
    }

    public User changePassword(User user, String currentPassword, String newPassword) {

        if (!passwordHasher.verifyPassword(currentPassword, user.getHashedPassword())) {
            throw new IllegalArgumentException("Invalid password.");
        }

        String newHashedPassword = passwordHasher.hashPassword(newPassword);

        user.setHashedPassword(newHashedPassword);

        userRepository.update(user);

        return user;
    }

    public User getUserById(int id) {

        Optional<User> result = userRepository.findUserById(id);

        if (result.isEmpty()) {
            throw new IllegalArgumentException("User not found.");
        }

        return result.get();
    }
}
