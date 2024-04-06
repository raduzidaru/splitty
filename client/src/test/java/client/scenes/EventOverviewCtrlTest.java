package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class EventOverviewCtrlTest {

    private EventOverviewCtrl eventOverviewCtrl;
    @Mock
    private ServerUtils serverUtils;
    private MainCtrl mainCtrl;
    private Event event1;
    private User user1;
    private Expense expense1;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mainCtrl = new MainCtrl();
        eventOverviewCtrl = new EventOverviewCtrl(serverUtils,mainCtrl);

        user1 = new User("user1", "mail1");

        event1 = new Event("event1", user1);
        event1.setId(1L);
        expense1 = new Expense("expense1", 2.0d, user1, event1);
        when(serverUtils.getEventById(1L)).thenReturn(event1);
        when(serverUtils.getExpenses(1L)).thenReturn(Arrays.asList(expense1));
        when(serverUtils.getUsers(1L)).thenReturn(Arrays.asList(user1));
        eventOverviewCtrl.getDataTest(event1);

    }

    @Test
    public void getEventTest(){
        assertEquals(event1,eventOverviewCtrl.getEvent());
    }

    @Test
    public void getUsersTest(){
        assertEquals(List.of(user1),eventOverviewCtrl.getUsers());
    }

    @Test
    public void addUserTest(){
        User user2 = new User("user2","mail2");
        eventOverviewCtrl.addUser(user2);
        assertEquals(Arrays.asList(user1,user2),eventOverviewCtrl.getUsers());
    }

    @Test
    public void addExpensesTest(){
        assertEquals(List.of(expense1),eventOverviewCtrl.getExpenses());
    }

    @Test
    public void addExpenseTest(){
        Expense expense2 = new Expense("bar",5.0,user1,event1);
        eventOverviewCtrl.addExpense(expense2);
        assertEquals(Arrays.asList(expense1,expense2),eventOverviewCtrl.getExpenses());
    }



}