package commons;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankDetailsTest {

    private BankDetails bankDetails;

    @BeforeEach
    void setUp(){
        bankDetails = new BankDetails("user",
                "Test123", "Test1234");
    }

    @Test
    void testConstructor(){
        assertNotNull(bankDetails);
    }

    @Test
    void getAccountHolder() {
        assertEquals("user", bankDetails.getAccountHolder());
    }

    @Test
    void getIban() {
        assertEquals("Test123", bankDetails.getIban());
    }

    @Test
    void getBic() {
        assertEquals("Test1234", bankDetails.getBic());
    }

    @Test
    void set() {
        bankDetails.set("user1", "123", "1234");
        BankDetails expected = new BankDetails("user1", "123", "1234");
        assertEquals(expected, bankDetails);
    }

    @Test
    void testEquals() {
        BankDetails equal = new BankDetails("user",
                "Test123", "Test1234");
        BankDetails notEqual = new BankDetails("user1",
                "Test123", "Test1234");
        assertEquals(equal, bankDetails);
        assertNotEquals(notEqual, bankDetails);
    }

    @Test
    void testHashCode() {
        BankDetails equal = new BankDetails("user",
                "Test123", "Test1234");
        BankDetails notEqual = new BankDetails("user1",
                "Test123", "Test1234");
        assertEquals(equal.hashCode(), bankDetails.hashCode());
        assertNotEquals(notEqual.hashCode(), bankDetails.hashCode());
    }

    @Test
    void testToString() {
        String expected = "accountHolder: user, IBAN: Test123, BIC: Test1234";
        assertEquals(expected, bankDetails.toString());
    }
}
