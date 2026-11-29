
package soa.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import soa.model.User;
import soa.repo.UserRepo;

@Component
public class AdminAccountCreator implements CommandLineRunner {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public AdminAccountCreator(
            UserRepo userRepo,
            PasswordEncoder passwordEncoder) {

        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (userRepo.findByUsername("admin_test").isPresent()) {
            System.out.println("Admin account already exists!");
            return;
        }

        User admin = new User();

        admin.setUsername("admin_test");
        admin.setPassword(passwordEncoder.encode("test123"));
        admin.setRole("ADMIN");

        userRepo.save(admin);

        System.out.println("ADMIN ACCOUNT CREATED SUCCESSFULLY!");
        System.out.println("Username: admin_test");
        System.out.println("Password: test123");
        System.out.println("Role: ADMIN");
    }
}
