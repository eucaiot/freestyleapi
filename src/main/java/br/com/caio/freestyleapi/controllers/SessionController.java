package br.com.caio.freestyleapi.controllers;

import br.com.caio.freestyleapi.domain.User;
import br.com.caio.freestyleapi.exceptions.UserException;
import br.com.caio.freestyleapi.services.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sessions")
public class SessionController {

    private final UserService userService;

    public SessionController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email,
                                        @RequestParam String password,
                                        HttpSession session) throws UserException {

        User user = userService.getUser(email, password);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("user", user);
            return ResponseEntity.ok("Logged in successfully");
        }

        return ResponseEntity.status(401).body("Invalid email or password");
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok("Logged out successfully");
    }
}
