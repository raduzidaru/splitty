package commons;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Participant {

    private String name;
    private List<Event> events;
    private List<Expense> expenses;

    public Participant(String name){
        this.name = name;
        events = new ArrayList<>();
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense){
        this.expenses.add(expense);
    }

    public void removeExpense(Expense expense){
        expenses.remove(expense);
    }

    public void addEvent(Event event){
        this.events.add(event);
    }

    public void removeEvent(Event event){
        events.remove(event);
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public List<Event> getEvents(){
        return this.events;
    }

    public List<Expense> getExpenses(){
        return this.expenses;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Participant that = (Participant) o;
        return Objects.equals(name, that.name) && Objects.equals(events, that.events) && Objects.equals(expenses, that.expenses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, events, expenses);
    }
}
