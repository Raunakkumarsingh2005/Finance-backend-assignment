package com.financeapp.config;

import com.financeapp.model.Role;
import com.financeapp.model.User;
import com.financeapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with sample users on first startup.
 * Includes one user for each role: ADMIN, ANALYST, VIEWER.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // only create if no users exist yet
        if (userRepository.count() == 0) {
            // Admin user - full access
            User admin = User.builder()
                    .username("admin")
                    .email("admin@financeapp.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .active(true)
                    .build();
            userRepository.save(admin);

            // Analyst user - can view and access insights/summaries
            User analyst = User.builder()
                    .username("analyst")
                    .email("analyst@financeapp.com")
                    .password(passwordEncoder.encode("analyst123"))
                    .role(Role.ANALYST)
                    .active(true)
                    .build();
            userRepository.save(analyst);

            // Viewer user - read-only access
            User viewer = User.builder()
                    .username("viewer")
                    .email("viewer@financeapp.com")
                    .password(passwordEncoder.encode("viewer123"))
                    .role(Role.VIEWER)
                    .active(true)
                    .build();
            userRepository.save(viewer);

            // Inactive user for testing - disabled account
            User inactive = User.builder()
                    .username("inactive")
                    .email("inactive@financeapp.com")
                    .password(passwordEncoder.encode("inactive123"))
                    .role(Role.VIEWER)
                    .active(false)
                    .build();
            userRepository.save(inactive);

            log.info("=================================================");
            log.info("Default users created:");
            log.info("  ADMIN:    username=admin, password=admin123");
            log.info("  ANALYST:  username=analyst, password=analyst123");
            log.info("  VIEWER:   username=viewer, password=viewer123");
            log.info("  INACTIVE: username=inactive, password=inactive123 (disabled)");
            log.info("=================================================");
        }
    }
}
