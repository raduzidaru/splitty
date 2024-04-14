package client.scenes;

import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.Expense;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

class EventExpensesCtrlTest {
    private EventExpensesCtrl eventExpensesCtrl;
    @Mock
    private EventOverviewCtrl eventOverviewCtrl;
    @Mock
    private ServerUtils serverUtils;
    @Mock
    private MainCtrl mainCtrl;
    @Mock
    private Translator translator;
    private Event event1;
    private User user1;
    private Expense expense1;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        eventExpensesCtrl = new EventExpensesCtrl(serverUtils,mainCtrl,eventOverviewCtrl,
                translator);

        user1 = new User("user1", "mail1");
        event1 = new Event("event1");
        event1.addParticipant(user1);
        event1.setId(1L);
        expense1 = new Expense("expense1", 2.0d, user1);

        when(eventOverviewCtrl.getEvent()).thenReturn(event1);
        when(eventOverviewCtrl.getExpenses()).thenReturn(Arrays.asList(expense1));
        doNothing().when(mainCtrl).showExpenseOverview(event1);
        doNothing().when(mainCtrl).showExpenseOverviewWithData(event1,expense1);
        doNothing().when(mainCtrl).showExpenseDetails(expense1);
    }

    @Test
    public void getEventTest(){
        assertEquals(event1, eventExpensesCtrl.getEvent());
    }

    @Test
    public void getExpensesTest(){
        assertEquals(Arrays.asList(expense1), eventExpensesCtrl.getExpenses());
    }

    @Test
    public void addExpensesTest(){
        try {
            eventExpensesCtrl.addExpense();
        } catch (Exception e) {
            fail("An unexpected exception was thrown: " + e.getMessage());
        }
    }

    @Test
    public void editExpenseTest(){
        try {
            eventExpensesCtrl.editExpense(expense1);
        } catch (Exception e) {
            fail("An unexpected exception was thrown: " + e.getMessage());
        }
    }

    @Test
    public void showExpenseDetailsTest(){
        try {
            eventExpensesCtrl.showExpenseDetails(expense1);
        } catch (Exception e) {
            fail("An unexpected exception was thrown: " + e.getMessage());
        }
    }


}