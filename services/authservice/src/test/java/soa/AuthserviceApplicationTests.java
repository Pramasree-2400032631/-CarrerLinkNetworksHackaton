
package soa;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import soa.model.User;
import soa.repo.UserRepo;
import soa.service.AuthService;
import soa.service.JwtService;

@ExtendWith(MockitoExtension.class)
class AuthserviceApplicationTests {

    @Mock
    private UserRepo userRepo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    // Test 1: Successful registration with encrypted password
    @Test
    void testRegisterUser() {
        User user = new User();
        user.setUsername("sree");
        user.setPassword("12345");
        user.setRole("JOB_SEEKER");

        when(userRepo.findByUsername("sree"))
                .thenReturn(Optional.empty());

        when(passwordEncoder.encode("12345"))
                .thenReturn("encryptedPassword");

        when(userRepo.save(user)).thenReturn(user);

        User result = authService.register(user);

        assertNotNull(result);
        assertEquals("encryptedPassword", result.getPassword());
        assertEquals("JOB_SEEKER", result.getRole());

        verify(userRepo).save(user);
    }

    // Test 2: Reject duplicate username
    @Test
    void testDuplicateUsername() {
        User user = new User();
        user.setUsername("sree");

        when(userRepo.findByUsername("sree"))
                .thenReturn(Optional.of(user));

        assertThrows(RuntimeException.class,
                () -> authService.register(user));

        verify(userRepo, never()).save(any(User.class));
    }

    // Test 3: Assign default role
    @Test
    void testDefaultRoleAssignment() {
        User user = new User();
        user.setUsername("newuser");
        user.setPassword("12345");
        user.setRole(null);

        when(userRepo.findByUsername("newuser"))
                .thenReturn(Optional.empty());

        when(passwordEncoder.encode("12345"))
                .thenReturn("encryptedPassword");

        when(userRepo.save(user)).thenReturn(user);

        User result = authService.register(user);

        assertEquals("JOB_SEEKER", result.getRole());
    }

    // Test 4: Successful login and JWT generation
    @Test
    void testSuccessfulLogin() {
        User user = new User();
        user.setUsername("sree");
        user.setPassword("encryptedPassword");
        user.setRole("JOB_SEEKER");

        when(userRepo.findByUsernameAndRole(
                "sree", "JOB_SEEKER"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "12345", "encryptedPassword"))
                .thenReturn(true);

        when(jwtService.generateToken(user))
                .thenReturn("valid.jwt.token");

        String token = authService.login(
                "sree", "12345", "JOB_SEEKER");

        assertEquals("valid.jwt.token", token);
        verify(jwtService).generateToken(user);
    }

    // Test 5: Reject incorrect password
    @Test
    void testIncorrectPassword() {
        User user = new User();
        user.setUsername("sree");
        user.setPassword("encryptedPassword");
        user.setRole("JOB_SEEKER");

        when(userRepo.findByUsernameAndRole(
                "sree", "JOB_SEEKER"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "wrongPassword", "encryptedPassword"))
                .thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> authService.login(
                        "sree", "wrongPassword", "JOB_SEEKER"));

        verify(jwtService, never()).generateToken(any(User.class));
    }

    // Test 6: Reject incorrect username or role
    @Test
    void testIncorrectRole() {
        when(userRepo.findByUsernameAndRole(
                "sree", "RECRUITER"))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> authService.login(
                        "sree", "12345", "RECRUITER"));

        verify(jwtService, never()).generateToken(any(User.class));
    }

    // Test 7: Generate and validate actual JWT claims
    @Test
    void testJwtTokenGeneration() {
        JwtService realJwtService = new JwtService();

        User user = new User();
        user.setId(1L);
        user.setUsername("sree");
        user.setRole("JOB_SEEKER");

        String token = realJwtService.generateToken(user);

        assertNotNull(token);
        assertEquals("sree",
                realJwtService.extractUsername(token));
        assertEquals("JOB_SEEKER",
                realJwtService.extractRole(token));
        assertEquals(1L,
                realJwtService.extractUserId(token));
    }

    // Test 8: Reject invalid JWT token
    @Test
    void testInvalidJwtToken() {
        JwtService realJwtService = new JwtService();

        assertThrows(RuntimeException.class,
                () -> realJwtService.extractClaims("invalid.token"));
    }
}
