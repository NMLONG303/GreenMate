package com.example.demo.controller; // Thay đổi package name phù hợp

import com.example.demo.dto.LoginRequest;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser); // 201 Created
        } catch (IllegalArgumentException e) {
            // Xử lý lỗi nghiệp vụ (ví dụ: số điện thoại trùng)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400 Bad Request
        } catch (Exception e) {
             // Xử lý các lỗi khác
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage()); // 500 Internal Server Error
        }
    }


    @GetMapping("/phone/{phoneNumber}")
    public ResponseEntity<User> getUserByPhoneNumber(@PathVariable String phoneNumber) {
         return userService.getUserByPhoneNumber(phoneNumber)
                .map(ResponseEntity::ok) // 200 OK
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404 Not Found
     }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Integer id, @RequestBody User userDetails) {
        User updatedUser = userService.updateUser(id, userDetails);
        return ResponseEntity.ok(updatedUser); // Trả về đối tượng đã cập nhật
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (RuntimeException e) { // Bắt lỗi User not found từ Service
            return ResponseEntity.notFound().build(); // 404 Not Found
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage()); // 500 Internal Server Error
        }
    }

    @PostMapping("/login") // Ánh xạ POST /api/users/login (hoặc /api/auth/login)
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) { // Nhận LoginRequest DTO từ body request
        try {
            // Gọi phương thức xác thực trong UserService
            User authenticatedUser = userService.authenticateUser(
                loginRequest.getPhoneNumber(), // Lấy số điện thoại/username từ DTO
                loginRequest.getPassword()    // Lấy mật khẩu thô từ DTO
            );

            return ResponseEntity.ok(authenticatedUser); // Trả về user object (ví dụ đơn giản) với status 200 OK

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage()); // Trả về 401 Unauthorized với message lỗi từ Service
        } catch (Exception e) {
            System.err.println("Lỗi không mong muốn khi xử lý đăng nhập: " + e.getMessage()); // Log lỗi ở server
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Đã xảy ra lỗi máy chủ."); // Trả về 500 Internal Server Error với message chung
        }
    }

}