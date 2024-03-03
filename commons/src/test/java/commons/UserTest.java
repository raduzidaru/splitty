package commons;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class UserTest {

    @Test
    void constructorTest(){
        User user = new User("Radu", "mail");
        assertNotNull(user);
    }

    @Test
    void getName() {
        User user = new User("Radu", "mail");
        assertEquals(user.getName(), "Radu");
    }

    @Test
    void setUsername() {
        User user = new User("Radu", "mail");
        user.setName("Dan");
        assertEquals(user.getName(), "Dan");
    }

    @Test
    void getEmailTest(){
        User user = new User("Radu", "mail");
        user.setEmail("radu.example@gmail.com");
        assertEquals("radu.example@gmail.com",user.getEmail());
    }

    @Test
    void toStringTest(){
        User user = new User("Radu", "mail");
        user.setEmail("radu.example@gmail.com");
        String result = "";
        result += "User named Radu with email: radu.example@gmail.com";
        assertEquals(result,user.toString());
    }

    @Test
    public void equalsHashCode() {
        User a = new User("a", "mail");
        User b = new User("a", "mail");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
    @Test
    public void notEqualsHashCode() {
        User a = new User("a", "mail");
        User b = new User("b", "mail2");
        assertNotEquals(a, b);
        assertNotEquals(a.hashCode(), b.hashCode());
    }
}
