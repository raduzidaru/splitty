package client.scenes;

import client.utils.ConfigReader;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EventOverviewCtrlTest {

    private EventOverviewCtrl eventOverviewCtrl;
    private StartScreenCtrl startScreenCtrl;
    private EventListCtrl eventListCtrl;
    @Mock
    private ServerUtils serverUtils;
    @Mock
    private MainCtrl mainCtrl;
    @Mock
    private Translator translator;
    @Mock
    private ConfigReader configReader;
    private Event event1;
    private User user1;
    private Expense expense1;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        eventOverviewCtrl = new EventOverviewCtrl(serverUtils,mainCtrl,startScreenCtrl,
                configReader, translator, eventListCtrl);

        user1 = new User("user1", "mail1");

        event1 = new Event("event1");
        event1.addParticipant(user1);
        event1.setId(1L);
        expense1 = new Expense("expense1", 2.0d, user1);
        when(serverUtils.getEventById(1L)).thenReturn(event1);
        when(serverUtils.getExpenses(1L)).thenReturn(Arrays.asList(expense1));
        when(serverUtils.getUsers(1L)).thenReturn(Arrays.asList(user1));
        doNothing().when(mainCtrl).showStartScreen();
        doNothing().when(mainCtrl).showInvitationScreen(event1);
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
    public void addExpensesTest(){
        assertEquals(List.of(expense1),eventOverviewCtrl.getExpenses());
    }

    @Test
    public void backTest(){
        try {
            eventOverviewCtrl.back();
        } catch (Exception e) {
            fail("An unexpected exception was thrown: " + e.getMessage());
        }
    }

    @Test
    public void sendInvitesTest(){
        try {
            eventOverviewCtrl.sendInvites();
        } catch (Exception e) {
            fail("An unexpected exception was thrown: " + e.getMessage());
        }
    }




}