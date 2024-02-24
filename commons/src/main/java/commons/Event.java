package commons;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Random;

public class Event {
    private String title;
    private String inviteCode;
    private ArrayList<Object> expenses;
    private ArrayList<Object> participants;
    private Object admin;

    public Event(String title, Object admin) {
        this.title = title;
        this.admin = admin;
        participants = new ArrayList<>();
        participants.add(admin);
        expenses = new ArrayList<>();
        inviteCode = randomCodeGenerator();
    }

    private String randomCodeGenerator() {
        char[] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        StringBuilder result = new StringBuilder();
        Random random = new SecureRandom();
        for(int i = 0; i < chars.length; i++){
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
    public boolean joinEvent(Object participant, String entryCode){
        if(!entryCode.equals(inviteCode)) return false;
        participants.add(participant);
        return true;
    }
}
