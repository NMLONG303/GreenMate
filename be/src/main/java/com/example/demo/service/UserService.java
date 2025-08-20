package com.example.demo.service; // Thay đổi package name phù hợp

import com.example.demo.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    Optional<User> getUserById(Integer id);
    Optional<User> getUserByPhoneNumber(String phoneNumber);
    List<User> getAllUsers();
    User updateUser(Integer id, User userDetails);
    void deleteUser(Integer id);
    boolean isPhoneNumberExists(String phoneNumber);
    User authenticateUser(String phoneNumber, String rawPassword); // Phương thức này đã có trong các VD trước

}