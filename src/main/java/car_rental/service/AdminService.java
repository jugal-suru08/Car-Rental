
package car_rental.service;

import car_rental.entity.User;
import car_rental.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        createUserIfNotExists("admin", "admin123", "ADMIN");
        createUserIfNotExists("user", "user123", "USER");
    }

    private void createUserIfNotExists(
            String username,
            String password,
            String role) {

        if (!userRepository.existsByUsername(username)) {

            User user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setRole(role);

            userRepository.save(user);
        }
    }
}
