package commons;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "participant")
public class Participant {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String username;

    @ManyToOne
    private User user;

    @ManyToOne
    private Event event;

    @OneToMany
    private List<Expense> paidExpenses;

    @ManyToMany
    private List<Expense> owedExpenses;

    @SuppressWarnings("unused")
    public Participant() {}

    public Participant(User user, Event event){
        this.username = user.getName();
        this.user = user;
        this.event = event;
        paidExpenses = new ArrayList<>();
        owedExpenses = new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public List<Expense> getOwedExpenses(){
        return this.owedExpenses;
    }

    public List<Expense> getPaidExpenses() {
        return paidExpenses;
    }

    public void addOwedExpense(Expense expense){
        this.owedExpenses.add(expense);
    }

    public void removeOwedExpense(Expense expense){
        owedExpenses.remove(expense);
    }

    public void addPaidExpense(Expense expense){
        this.paidExpenses.add(expense);
    }

    public void removePaidExpense(Expense expense){
        paidExpenses.remove(expense);
    }

    public String getUsername(){
        return this.username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public Event getEvent(){
        return this.event;
    }

    public void setEvent(Event event){
        this.event = event;
    }

    @Override
    public String toString() {
        String result = "";
        result = result + "Participant named " + this.username
                        + " assigned to event " + this.event.getTitle()
                        + " with the following expenses:\n";
        for(Expense expense : owedExpenses){
            result += expense.toString() + "\n";
        }
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Participant that = (Participant) o;
        return Objects.equals(username, that.username) && Objects.equals(event, that.event) && Objects.equals(owedExpenses, that.owedExpenses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, event, owedExpenses);
    }
}
