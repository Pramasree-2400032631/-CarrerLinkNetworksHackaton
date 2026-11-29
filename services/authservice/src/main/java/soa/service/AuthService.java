
package soa.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import soa.model.User;
import soa.repo.UserRepo;

@Service
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepo userRepo,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {

        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // REGISTER
    public User register(User user) {

        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("JOB_SEEKER");
        }

        // ADMIN registration is not allowed publicly
        if (!user.getRole().equals("JOB_SEEKER")
                && !user.getRole().equals("RECRUITER")) {

            throw new RuntimeException(
                    "Invalid role. Admin registration is not allowed."
            );
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return userRepo.save(user);
    }

    // LOGIN
    public String login(String username,
                        String password,
                        String role) {

        User user = userRepo
                .findByUsernameAndRole(username, role)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Invalid username, password or role"
                        )
                );

        if (!passwordEncoder.matches(
                password,
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid username, password or role"
            );
        }

        return jwtService.generateToken(user);
    }

    // ADMIN FEATURE 1: VIEW ALL USERS
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // TEMPORARY: RESET EXISTING ADMIN PASSWORD
    public void resetAdminPassword(String username,
                                   String newPassword) {

        User user = userRepo
                .findByUsernameAndRole(username, "ADMIN")
                .orElseThrow(() ->
                        new RuntimeException("Admin account not found")
                );

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        userRepo.save(user);
    }
}
