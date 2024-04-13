package server.api;

import commons.User;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.HttpClients;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import server.service.UserService;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class UserControllerTest {

    @Mock
    private UserService userService;
    private UserController userController;

    private User user1;
    private User user2;


    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        userController = new UserController(userService);
        User user1 = new User("user1", "mail1");
        User user2 = new User("user2", "mail2");
    }

    @Test
    public void testGetUsers(){
        List<User> users = Arrays.asList(user1,user2);

        when(userService.getUsers()).thenReturn(users);

        List<User> result = userController.getUsers();

        assertEquals(users, result);
        verify(userService, times(1)).getUsers();
    }

    @Test
    public void testCreateUser(){
        when(userService.createUser(user1)).thenReturn(user1);

        User result = userController.createUser(user1);

        assertEquals(user1, result);
        verify(userService, times(1)).createUser(user1);
    }

    @Test
    public void testGetUserById(){
        when(userService.getUserById(1L)).thenReturn(user1);

        User result = userController.getUserById(1L);

        assertEquals(user1, result);
        verify(userService, times(1)).getUserById(1L);
    }

    @Test
    public void testUpdateUser(){
        when(userService.updateUser(1L, user2)).thenReturn(user2);

        User result = userController.updateUser(1L, user2);

        assertEquals(user2, result);
        verify(userService, times(1)).updateUser(1L, user2);
    }

    @Test
    public void testDeleteUser(){
        when(userService.deleteUser(1L)).thenReturn(true);
        userController.deleteUser(1L);

        verify(userService, times(1)).deleteUser(1L);
    }

    @Test
    public void testUserNotFound() throws IOException {
        String apiUrl = "http://localhost:8080/api/v1/user/-1";
        HttpGet request = new HttpGet(apiUrl);
        HttpClient httpClient = HttpClients.createDefault();
        HttpResponse response = httpClient.execute(request);
        assertEquals(404, response.getStatusLine().getStatusCode());
    }

}
