package server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import server.Password;

@Service
public class AuthService {
    private final Password password;

    @Autowired
    public AuthService(Password password) {
        this.password = password;
    }

    public Boolean isPasswordCorrect(String input) {
        return password.validate(input);
    }
}
