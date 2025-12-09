package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.User;
import br.com.caio.freestyleapi.exceptions.UserException;
import br.com.caio.freestyleapi.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUser(String email, String password) throws UserException {
        return userRepository.findByEmailAndPassword(email, password)
                .orElseThrow(() -> new UserException("User not found", HttpStatus.NOT_FOUND.value()));
    }

    public boolean exists(String email) {
        return userRepository.existsByEmail(email);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

}
