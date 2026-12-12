package car_rental.controller;

import car_rental.security.JwtService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger logger =
            LoggerFactory.getLogger(AuthController.class);

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {

        String username = request.get("username");

        logger.info("Login attempt for username: {}", username);

        String password = request.get("password");

        if ("admin".equals(username) && "admin123".equals(password)) {

            String token = jwtService.generateToken(username, "ADMIN");

            logger.info("Login succeeded for username: {}", username);
            return ResponseEntity.ok(Map.of("token", token));
        }

        if ("user".equals(username) && "user123".equals(password)) {

            String token = jwtService.generateToken(username, "USER");

            logger.info("Login succeeded for username: {}", username);
            return ResponseEntity.ok(Map.of("token", token));
        }

        logger.warn("Login failed for username: {}", username);
        return ResponseEntity.status(401)
                .body(Map.of("message", "Invalid username or password"));
    }
}
