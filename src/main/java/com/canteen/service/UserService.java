
package com.canteen.service;

import com.canteen.dao.UserDAO;
import com.canteen.model.User;
import com.canteen.util.PasswordUtil;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    // Register a new student
    public boolean register(User user) throws Exception {

        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (user.getEmail() == null ||
                !user.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Enter a valid email.");
        }

        if (user.getPassword() == null ||
                user.getPassword().length() < 6) {
            throw new IllegalArgumentException(
                    "Password must contain at least 6 characters.");
        }

        // Never allow public registration as ADMIN
        user.setRole("STUDENT");

        // Hash password before storing it
        user.setPassword(
                PasswordUtil.hashPassword(user.getPassword())
        );

        return userDAO.addUser(user);
    }

    // Authenticate a user
    public User login(String email, String password) {

        if (email == null || email.isBlank() ||
                password == null || password.isEmpty()) {
            return null;
        }

        User user = userDAO.getUserByEmail(email.trim());

        if (user == null) {
            return null;
        }

        String storedPassword = user.getPassword();

        if (storedPassword == null ||
                !PasswordUtil.verifyPassword(password, storedPassword)) {
            return null;
        }

        // Upgrade old plain-text demo password after successful login
        if (!PasswordUtil.isHashed(storedPassword)) {
            String newHash = PasswordUtil.hashPassword(password);
            userDAO.updatePassword(user.getEmail(), newHash);
            user.setPassword(newHash);
        }

        return user;
    }
}
