package com.studyplanner.service;

import com.studyplanner.model.user;
import com.studyplanner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    // 🔥 ADD THIS (store current logged-in user)
    private user currentUser;

    // ✅ LOGIN
    public boolean login(String username, String password) {

        user user = repo.findByUsername(username);

        if (user == null) return false;

        if (user.getPassword().equals(password)) {
            currentUser = user;   // 🔥 IMPORTANT
            return true;
        }

        return false;
    }

    // 🔥 REPLACE this method
    public user getCurrentUser() {
        return currentUser;
    }
}