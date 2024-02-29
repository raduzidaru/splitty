package commons;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

    @Test
    void toStringTest(){
        User user = new User("Radu");
        user.setEmail("radu.example@gmail.com");
        String result = "";
        result += "User named Radu with email: radu.example@gmail.com";
        assertEquals(result,user.toString());
    }
    @Test
    void toStringNoEmailTest(){
        User user = new User("Radu");
        String result = "";
        result += "User named Radu";
        assertEquals(result,user.toString());
    }

    @Test
    public void equalsHashCode() {
        User a = new User("a");
        User b = new User("a");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
    @Test
    public void notEqualsHashCode() {
        User a = new User("a");
        User b = new User("b");
        assertNotEquals(a, b);
        assertNotEquals(a.hashCode(), b.hashCode());
    }
}
