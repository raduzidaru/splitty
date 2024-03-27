package client.scenes;

import client.components.ParticipantComponent;
import client.components.ParticipantCreateModal;
import client.utils.ServerUtils;
import commons.Event;
import commons.User;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

import java.util.Collections;
import java.util.LinkedList;

public class EventParticipantsCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;

    @FXML
    private VBox container;

    @Inject
    public EventParticipantsCtrl(
            ServerUtils server,
            MainCtrl mainCtrl,
            EventOverviewCtrl eventCtrl
    ) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
    }

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public void addParticipant(){
        mainCtrl.createModal(new ParticipantCreateModal(this.mainCtrl, this));
    }

    public void loadContents() {
        LinkedList<ParticipantComponent> participants = new LinkedList<>();
        for (User user : getEvent().getUsers()) {
            ParticipantComponent item = new ParticipantComponent(mainCtrl);
            item.setPrimaryText(user.getName());
            item.setSecondaryText(user.getEmail());
            item.setBankDetails(user.getBankDetails());
            item.setEvent(eventCtrl.getEvent());
            // TODO: Make not random
            item.setValue((Math.random() - 0.5) * 2000);
            participants.add(item);
        }
        // Sort according to their value, highest first
        Collections.sort(participants);
        Collections.reverse(participants);
        container.getChildren().setAll(participants);
    }
}
