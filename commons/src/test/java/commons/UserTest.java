package commons;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class UserTest {

    @Test
    void constructorTest(){
        User user = new User("Radu");
        assertNotNull(user);
    }

    @Test
    void getName() {
        User user = new User("Radu");
        assertEquals(user.getName(), "Radu");
    }

    @Test
    void setUsername() {
        User user = new User("Radu");
        user.setName("Dan");
        assertEquals(user.getName(), "Dan");
    }

    @Test
    void getEmailTest(){
        User user = new User("Radu");
        user.setEmail("radu.example@gmail.com");
        assertEquals("radu.example@gmail.com",user.getEmail());
    }
}
