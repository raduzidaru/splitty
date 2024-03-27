package server.api;

import commons.Event;
import commons.Expense;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.database.EventRepository;
import server.database.ExpenseRepository;
import server.service.EventService;
import server.service.ExpenseService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExpenseControllerTest {

    private ExpenseController sut;
    private ExpenseService expenseService;
    private ExpenseRepository expenseRepository;

    private EventController eventController;
    private EventService eventService;
    private EventRepository eventRepository;

    private Event event1;
    private Event event2;
    private Expense expense1;
    private Expense expense2;

    @BeforeEach
    public void setup(){
        expenseRepository = new TestExpenseRepository();
        eventRepository = new TestEventRepository();

        expenseService = new ExpenseService(expenseRepository, eventRepository);
        eventService = new EventService(eventRepository, null);

        sut = new ExpenseController(expenseService);
        eventController = new EventController(eventService);

        event1 = new Event("event_1");
        event2 = new Event("event_2");

        expense1 = new Expense("expense_1", 15.5,
                new User("Dwayne", "dwayne@gmail.com"), event1);
        expense2 = new Expense("expense_2", 0.55,
                new User("Rock", "rock@gmail.ro"), event1);

        eventController.addEvent(event1);
        eventController.addEvent(event2);
    }

    // create expense
    @Test
    public void createExpense(){
        expense1.setEvent(event1);
        expense2.setEvent(event2);

        sut.createExpense(event1.getId(), expense1);
        sut.createExpense(event2.getId(), expense2);

        assertEquals(1, expense1.getId());
        assertEquals(2, expense2.getId());
        assertTrue(((TestExpenseRepository)expenseRepository).calledMethods.contains("save"));
    }

    // modify expense
    @Test
    public void modifyExpense(){
        expense1.setEvent(event1);
        sut.createExpense(event1.getId(), expense1);

        User u = expense1.getPayer();
        Expense e = new Expense("new_title", 13.7, u, event1);
        sut.editExpense(event1.getId(), expense1.getId(), e);

        assertEquals("new_title", expense1.getTitle());
        assertEquals(13.7, expense1.getAmount());
        assertEquals(u, expense1.getPayer()); // payer doesn't actually change
        assertTrue(((TestExpenseRepository)expenseRepository).calledMethods.contains("findById"));
    }

    // delete expense

    // get expenses without tag

    // get expenses with empty tag

    // TODO get expenses by tag

    // get expense by id
}
