
package soa.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import soa.model.User;
import soa.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    // LOGIN
    @PostMapping("/login")
    public Map<String, String> login(
            @RequestBody Map<String, String> loginData) {

        String username = loginData.get("username");
        String password = loginData.get("password");
        String role = loginData.get("role");

        String token = authService.login(
                username,
                password,
                role
        );

        return Map.of("token", token);
    }

    // ADMIN FEATURE 1: VIEW ALL USERS
    @GetMapping("/admin/users")
    public List<Map<String, Object>> getAllUsers() {

        return authService.getAllUsers()
                .stream()
                .map(user -> Map.<String, Object>of(
                        "id", user.getId(),
                        "username", user.getUsername(),
                        "role", user.getRole()
                ))
                .toList();
    }

    // TEMPORARY ADMIN PASSWORD RESET
    @PostMapping("/reset-admin-password")
    public String resetAdminPassword(
            @RequestBody Map<String, String> data) {

        String username = data.get("username");
        String newPassword = data.get("newPassword");

        if (username == null || newPassword == null
                || newPassword.length() < 8) {
            throw new IllegalArgumentException(
                    "Username and a password of at least 8 characters are required"
            );
        }

        authService.resetAdminPassword(username, newPassword);

        return "Admin password reset successfully";
    }
}
