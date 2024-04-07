package commons;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UserTest {

    static final BankDetails BANK_DETAILS = new BankDetails("a", "b", "c");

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
        assertNull(user.getBankDetails());
    }

    @Test
    void setBankDetails(){
        User user = new User("Tim", "mail");
        user.setBankDetails(BANK_DETAILS);
        BankDetails bd = user.getBankDetails();
        assertNotNull(bd);
        assertEquals(bd.getAccountHolder(), "a");
        assertEquals(bd.getIban(), "b");
        assertEquals(bd.getBic(), "c");
    }

    @Test
    void setBankDetailsNull(){
        User user = new User("Tim", "mail");
        user.setBankDetails(BANK_DETAILS);
        assertThrows(
                IllegalArgumentException.class,
                () -> user.getBankDetails().set("c", null, "a")
        );
        assertEquals(user.getBankDetails().getAccountHolder(), "a");
    }

    @Test
    void removeBankDetails(){
        User user = new User("Tim", "mail");
        user.setBankDetails(BANK_DETAILS);
        user.removeBankDetails();
        assertNull(user.getBankDetails());
    }


    @Test
    void toStringTest(){
        User user = new User("Radu", "mail");
        user.setEmail("radu.example@gmail.com");
        String result = "";
        result += "Radu";
        assertEquals(result,user.toString());
    }

    @Test
    void bankDetailsToStringTest() {
        assertEquals(BANK_DETAILS.toString(), "accountHolder: a, IBAN: b, BIC: c");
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
