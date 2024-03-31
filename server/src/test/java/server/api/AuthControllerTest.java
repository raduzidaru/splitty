package server.api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.Password;
import server.service.AuthService;

import static org.junit.jupiter.api.Assertions.*;

public class AuthControllerTest {

    private Password password;
    private AuthService authService;

    private AuthController authController;

    @BeforeEach
    public void setup(){
        password = new Password();
        authService = new AuthService(password);
        authController = new AuthController(authService);
    }

    @Test
    public void testPasswordCorrect(){
        assertTrue(authController.validatePassword(password.getValue()));
    }

    @Test
    public void testPasswordIncorrect(){
        assertFalse(authService.isPasswordCorrect(password.getValue() + "!"));
    }
}
