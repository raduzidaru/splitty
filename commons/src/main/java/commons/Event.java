package commons;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Event {
    private String title;
    private final String inviteCode;
    private ArrayList<Object> expenses;
    private ArrayList<Object> participants;
    private final Object admin;

    public Event(String title, Object admin) {
        this.title = title;
        this.admin = admin;
        participants = new ArrayList<>();
        participants.add(admin);
        expenses = new ArrayList<>();
        inviteCode = randomCodeGenerator(8);
    }

    /**
     * Generates a length-digit random code each time
     * @return the length-digit code
     */
    private String randomCodeGenerator(int length) {
        char[] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
        StringBuilder result = new StringBuilder();
        Random random = new SecureRandom();
        for(int i = 0; i < length; i++){
            result.append(chars[random.nextInt(chars.length)]);
        }
        return result.toString();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ArrayList<Object> getParticipants() {
        return participants;
    }

    public void addParticipant(Object participant) {
        if(!participants.contains(participant)){
        this.participants.add(participant);
        }
    }

    public void removeParticipant(Object participant) {
        if(participants.contains(participant)){
            this.participants.remove(participant);
        }
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public ArrayList<Object> getExpenses() {
        return expenses;
    }

    public void addExpense(Object expense){
        this.expenses.add(expense);
    }

    public Object getAdmin() {
        return admin;
    }

    /**
     * Attempt to join a certain event using an invite code
     * @param participant the participant trying to connect
     * @param entryCode the code they are attempting to enter with
     * @return true if joined successfully, false otherwise
     */
    public boolean join(Object participant, String entryCode){
        if(!entryCode.equals(inviteCode)) return false;
        participants.add(participant);
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return Objects.equals(title, event.title) && Objects.equals(inviteCode, event.inviteCode) && Objects.equals(expenses, event.expenses) && Objects.equals(participants, event.participants) && Objects.equals(admin, event.admin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, inviteCode, expenses, participants, admin);
    }
}
