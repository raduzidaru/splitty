package server;

import commons.Event;
import org.springframework.stereotype.Component;

@Component
public class Password {
    private final String value;

    public Password() {
        this.value = Event.generateRandomCode(8);

        // Print password to console
        System.out.println();
        System.out.println("Admin password:");
        System.out.println(value);
        System.out.println();
    }

    public String getValue() {
        return value;
    }

    /**
     * Check whether an input matches the generated password
     * @param input The input to validate
     * @return A boolean
     */
    public boolean validate(String input) {
        return value.equals(input);
    }
}
