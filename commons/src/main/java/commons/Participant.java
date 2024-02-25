package commons;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Participant {

    private String name;
    private Event event;
    private List<Expense> expenses;

    public Participant(String name, Event event){
        this.name = name;
        this.event = event;
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense){
        this.expenses.add(expense);
    }

    public void removeExpense(Expense expense){
        expenses.remove(expense);
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Event getEvent(){
        return this.event;
    }

    public void setEvent(Event event){
        this.event = event;
    }

    public List<Expense> getExpenses(){
        return this.expenses;
    }

    @Override
    public String toString() {
        String result = "";
        result = result + "Participant named " + this.name
                        + " assigned to event " + this.event.getTitle()
                        + " with the following expenses:\n";
        for(Expense expense : expenses){
            result += expense.toString() + "\n";
        }
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Participant that = (Participant) o;
        return Objects.equals(name, that.name) && Objects.equals(event, that.event) && Objects.equals(expenses, that.expenses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, event, expenses);
    }
}
