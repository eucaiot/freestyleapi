package br.com.caio.freestyleapi.controllers;

import br.com.caio.freestyleapi.domain.User;
import br.com.caio.freestyleapi.dtos.auth.LoginRequest;
import br.com.caio.freestyleapi.dtos.auth.LoginResponse;
import br.com.caio.freestyleapi.exceptions.UserException;
import br.com.caio.freestyleapi.services.JwtService;
import br.com.caio.freestyleapi.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jwt")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest body) throws UserException {
        String email = body.email();
        String password = body.password();

        User user = userService.getUser(email, password);

        if (user.getPassword().equals(password)) {
            var token = jwtService.generateToken(user.getId());
            return ResponseEntity.ok(new LoginResponse(token));
        }

        return ResponseEntity.status(401).build();
    }
}