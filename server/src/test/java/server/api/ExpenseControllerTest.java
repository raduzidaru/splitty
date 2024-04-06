package server.api;

import commons.Event;
import commons.Expense;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import server.service.ExpenseService;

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

        expense1 = new Expense("expense_1", 15.5, user1, event1);
        expense2 = new Expense("expense_2", 0.55, user2, event1);
    }

    @Test
    public void createExpense(){
        Long id1 = event1.getId();
        Long id2 = event2.getId();
        when(expenseService.createExpense(id1, expense1)).thenReturn(expense1);
        when(expenseService.createExpense(id2, expense2)).thenReturn(expense2);

        Expense result1 = expenseController.createExpense(id1, expense1);
        Expense result2 = expenseController.createExpense(id2, expense2);

        assertEquals(expense1, result1);
        assertEquals(expense2, result2);
        verify(expenseService, times(1)).createExpense(id1, expense1);
        verify(expenseService, times(1)).createExpense(id2, expense2);
    }

    @Test
    public void modifyExpense(){
        Long id1 = event1.getId();
        Expense newExpense = new Expense("new_title", 13.7, expense1.getPayer(), event1);
        when(expenseService.editExpense(id1, expense1.getId(), newExpense)).thenReturn(newExpense);

        Expense result = expenseController.editExpense(id1, expense1.getId(), newExpense);

        assertEquals(newExpense, result);
        verify(expenseService, times(1)).editExpense(id1, expense1.getId(), newExpense);
    }

    @Test
    public void testGetExpenses(){
        Long id1 = event1.getId();
        List<Expense> expenses = List.of(expense1,expense2);
        ResponseEntity<List<Expense>> re = new ResponseEntity<>(expenses, HttpStatus.OK);
        when(expenseService.getExpenses(id1, "")).thenReturn(re);

        List<Expense> result = expenseController.getExpenses(id1, "").getBody();

        assertEquals(expenses, result);
        verify(expenseService, times(1)).getExpenses(id1,"");
    }

    @Test
    public void testGetExpenses2(){
        Long id1 = event1.getId();
        List<Expense> expenses = List.of(expense1,expense2);
        ResponseEntity<List<Expense>> re = new ResponseEntity<>(expenses, HttpStatus.OK);
        when(expenseService.getExpenses(id1, "")).thenReturn(re);

        List<Expense> result = expenseController.getExpenses(id1).getBody();

        assertEquals(expenses, result);
        verify(expenseService, times(1)).getExpenses(id1,"");
    }

    @Test
    public void testGetExpenseById(){
        Long id1 = event1.getId();
        ResponseEntity<Expense> re = new ResponseEntity<>(expense1, HttpStatus.OK);
        when(expenseService.getExpense(id1, expense1.getId())).thenReturn(re);

        Expense result = expenseController.getExpenseById(id1, expense1.getId()).getBody();

        assertEquals(expense1, result);
        verify(expenseService, times(1)).getExpense(id1,expense1.getId());
    }

    @Test
    public void testDeleteExpense(){
        Long id1 = event1.getId();
        ResponseEntity<Expense> re = new ResponseEntity<>(expense1, HttpStatus.OK);
        when(expenseService.deleteExpense(id1, expense1.getId())).thenReturn(re);

        Expense result = expenseController.deleteExpense(id1, expense1.getId()).getBody();

        assertEquals(expense1, result);
        verify(expenseService, times(1)).deleteExpense(id1,expense1.getId());
    }
}
