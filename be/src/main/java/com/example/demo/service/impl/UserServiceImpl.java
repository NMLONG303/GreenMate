package com.example.demo.service.impl; // Thay đổi package name phù hợp

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Cần dependency spring-security-crypto

    @Autowired
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public User createUser(User user) {
        if (userRepository.existsByPhoneNumber(user.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number already exists: " + user.getPhoneNumber());
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
             throw new IllegalArgumentException("Password cannot be empty");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword())); // Mã hóa mật khẩu

        // Đảm bảo các giá trị mặc định được thiết lập nếu không có
        if (user.getCreatedAt() == null) {
             user.setCreatedAt(LocalDateTime.now());
        }
        if (user.getLevel() == null) {
             user.setLevel(1);
        }
        if (user.getRewardPoints() == null) {
            user.setRewardPoints(0);
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber);
    }


    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public User updateUser(Integer id, User userDetails) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id)); // Sử dụng orElseThrow

        // Cập nhật các thuộc tính từ userDetails (trừ id, createdAt, password - dùng phương thức riêng)
        if (userDetails.getFullName() != null) {
            existingUser.setFullName(userDetails.getFullName());
        }
        if (userDetails.getAddress() != null) {
            existingUser.setAddress(userDetails.getAddress());
        }
        if (userDetails.getPhoneNumber() != null ) {
        	existingUser.setPhoneNumber(userDetails.getPhoneNumber());
        }
        if (userDetails.getLevel() != null) {
             existingUser.setLevel(userDetails.getLevel());
         }
         if (userDetails.getRewardPoints() != null) {
             existingUser.setRewardPoints(userDetails.getRewardPoints());
         }


        return userRepository.save(existingUser);
    }

    @Override
    @Transactional
    public void deleteUser(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id " + id);
        }
        userRepository.deleteById(id);
    }

     @Override
     @Transactional(readOnly = true)
     public boolean isPhoneNumberExists(String phoneNumber) {
         return userRepository.existsByPhoneNumber(phoneNumber);
     }
     public User authenticateUser(String phoneNumber, String rawPassword) {
         // 1. Tìm user theo số điện thoại (hoặc username/email)
         User user = userRepository.findByPhoneNumber(phoneNumber)
                 // Nếu không tìm thấy, ném lỗi (tránh tiết lộ user có tồn tại không)
                 .orElseThrow(() -> new RuntimeException("Số điện thoại hoặc mật khẩu không đúng")); // Thông báo lỗi chung

         if (passwordEncoder.matches(rawPassword, user.getPassword())) {
             // Mật khẩu khớp - Xác thực thành công
             // TODO: Trong ứng dụng thực tế, bạn có thể tạo và trả về JWT token ở đây
             return user; // Trả về đối tượng user đã xác thực (ví dụ đơn giản)
         } else {
             // Mật khẩu không khớp
             // Ném lỗi xác thực thất bại
             throw new RuntimeException("Số điện thoại hoặc mật khẩu không đúng"); // Thông báo lỗi chung
         }

    // Triển khai các phương thức khác...
     }
}