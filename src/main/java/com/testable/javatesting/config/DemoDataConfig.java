package com.testable.javatesting.config;

import com.testable.javatesting.model.Role;
import com.testable.javatesting.model.UserAccount;
import com.testable.javatesting.repository.UserAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Seeds demo accounts only when JAVA_TESTING_DEMO_PASSWORD is set in the environment.
 * The repository never contains a real or default production secret.
 */
@Configuration
public class DemoDataConfig {

    @Bean
    CommandLineRunner seedUsers(UserAccountRepository users, PasswordEncoder encoder, Environment env) {
        return args -> {
            String demoPassword = env.getProperty("JAVA_TESTING_DEMO_PASSWORD", "");
            if (demoPassword.isBlank() || users.count() > 0) {
                return;
            }
            String hash = encoder.encode(demoPassword);
            users.save(account("admin", hash, Role.ADMIN));
            users.save(account("manager", hash, Role.MANAGER));
            users.save(account("member", hash, Role.MEMBER));
        };
    }

    private static UserAccount account(String username, String hash, Role role) {
        UserAccount user = new UserAccount();
        user.setUsername(username);
        user.setPasswordHash(hash);
        user.setRole(role);
        user.setActive(true);
        return user;
    }
}
