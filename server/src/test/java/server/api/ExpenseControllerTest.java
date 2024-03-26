package server.api;

import commons.Event;
import commons.Expense;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import server.service.EventService;
import server.service.ExpenseService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ExpenseControllerTest {

    @Mock
    private ExpenseService expenseService;

    private ExpenseController expenseController;

    private Event event1;
    private Event event2;
    private Expense expense1;
    private Expense expense2;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        expenseController = new ExpenseController(expenseService);

        User user1 = new User("Dwayne", "dwayne@gmail.com");
        User user2 = new User("Rock", "rock@gmail.ro");
        event1 = new Event("event_1");
        event2 = new Event("event_2");
        expense1 = new Expense("expense_1", 15.5, user1);
        expense2 = new Expense("expense_2", 0.55, user2);
    }

    @Test
    public void testCreateExpense() {
        when(expenseService.createExpense(event1.getId(), expense1)).thenReturn(expense1);
        when(expenseService.createExpense(event2.getId(), expense2)).thenReturn(expense2);

        Expense result1 = expenseController.createExpense(event1.getId(), expense1);
        Expense result2 = expenseController.createExpense(event2.getId(), expense2);

        assertEquals(expense1, result1);
        assertEquals(expense2, result2);
        verify(expenseService, times(1)).createExpense(event1.getId(), expense1);
        verify(expenseService, times(1)).createExpense(event2.getId(), expense2);
    }

    @Test
    public void testEditExpense() {
        Expense newExpense = new Expense("new_title", 13.7, expense1.getPayer());
        when(expenseService.editExpense(event1.getId(), expense1.getId(), newExpense)).thenReturn(newExpense);

        Expense result = expenseController.editExpense(event1.getId(), expense1.getId(), newExpense);

        assertEquals(newExpense, result);
        verify(expenseService, times(1)).editExpense(event1.getId(), expense1.getId(), newExpense);
    }

    // Todo: add more tests for other methods in the ExpenseController class
}
