package client.scenes;

import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

class EventParticipantsCtrlTest {

    private EventParticipantsCtrl eventParticipantsCtrl;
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

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        eventParticipantsCtrl = new EventParticipantsCtrl(serverUtils,mainCtrl,eventOverviewCtrl,
                translator);

        user1 = new User("user1", "mail1");
        event1 = new Event("event1");
        event1.addParticipant(user1);
        event1.setId(1L);

        when(eventOverviewCtrl.getEvent()).thenReturn(event1);
        doNothing().when(mainCtrl).showExpenseOverview(event1);
        eventOverviewCtrl.getDataTest(event1);
    }

    @Test
    public void getEventTest(){
        assertEquals(event1, eventParticipantsCtrl.getEvent());
    }

}