package commons;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    void getBankDetailsEmpty(){
        User user = new User("Tim", "mail");
        assertNull(user.getAccountHolderName());
        assertNull(user.getIban());
        assertNull(user.getBic());
    }

    @Test
    void setBankDetails(){
        User user = new User("Tim", "mail");
        user.setBankDetails("a", "b", "c");
        assertEquals(user.getAccountHolderName(), "a");
        assertEquals(user.getIban(), "b");
        assertEquals(user.getBic(), "c");
    }

    @Test
    void setBankDetailsNull(){
        User user = new User("Tim", "mail");
        assertThrows(
                IllegalArgumentException.class,
                () -> user.setBankDetails("a", null, "c")
        );
    }

    @Test
    void removeBankDetails(){
        User user = new User("Tim", "mail");
        user.setBankDetails("a", "b", "c");
        user.removeBankDetails();
        assertNull(user.getAccountHolderName());
        assertNull(user.getIban());
        assertNull(user.getBic());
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
