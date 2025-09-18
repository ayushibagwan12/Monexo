package com.invest_project.services;


import com.invest_project.entites.User;
import com.invest_project.repository.UserDao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component

public class UserService {
    @Autowired
    private UserDao userDao;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User findAll(String username) {
        List<User> list = this.userDao.findAll();
        return (User) list;
    }

    public User addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userDao.save(user);
    }
    public Optional<User> findByEmail(String email) {
        return userDao.findByEmail(email);
    }
    public boolean checkPassword(User user, String rawPassword) {
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }
    public User findById(Integer userId) {
        return userDao.findById(userId).orElse(null);
    }


}
