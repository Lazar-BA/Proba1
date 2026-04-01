package vujovic.net.Proba1.service;

import vujovic.net.Proba1.entity.User;

import java.util.List;

public interface UserService {

    User insertUser(User user);
    User updateUserById(User user, Long id);
    void deleteUserById(Long id);
    List<User> getAllUsers();
    User getUserById(Long id);
}