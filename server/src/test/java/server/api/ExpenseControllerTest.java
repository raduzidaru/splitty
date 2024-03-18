package server.api;

import commons.Event;
import commons.Expense;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.database.EventRepository;
import server.service.EventService;
import server.service.ExpenseService;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExpenseControllerTest {

    private ExpenseService expenseService;
    private ExpenseController sut;

    private EventService eventService;
    private EventController eventController;

    private Event event1;
    private Event event2;
    private Expense expense1;
    private Expense expense2;

    @BeforeEach
    public void setup(){
        EventRepository eventRepository = new TestEventRepository();
        expenseService = new ExpenseService(new TestExpenseRepository(), eventRepository);
        sut = new ExpenseController(expenseService);

        // Eduard used null as well so it should be fine
        eventService = new EventService(eventRepository, null);
        eventController = new EventController(eventService);

        event1 = new Event("event_1");
        event2 = new Event("event_2");

        expense1 = new Expense("expense_1", 15.5,
                new User("Dwayne", "dwayne@gmail.com"));
        expense2 = new Expense("expense_2", 0.55,
                new User("Rock", "rock@gmail.ro"));
    }

    // create expense
    @Test
    public void createTest(){
        assertEquals(0, event1.getId());
        assertEquals(0, event2.getId());

        eventController.addEvent(event1);
        eventController.addEvent(event2);

        assertEquals(1, event1.getId());
        assertEquals(2, event2.getId());

        expense1.setEvent(event1);
        expense2.setEvent(event2);

        sut.createExpense(event1.getId(), expense1);
        sut.createExpense(event2.getId(), expense2);

        assertEquals(1, expense1.getId());
        assertEquals(2, expense2.getId());
    }

    // modify expense

    // delete expense

    // get expenses without tag

    // get expenses with emtpy tag

    // TODO get expenses by tag

    // get expense by id
}
