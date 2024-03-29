package client.scenes;

import client.components.ParticipantComponent;
import client.components.ParticipantCreateModal;
import client.utils.ServerUtils;
import commons.Event;
import commons.User;
import jakarta.inject.Inject;
import javafx.application.Platform;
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

    public void setup() {
        server.registerForMessage("/topic/" + this.eventCtrl.getEvent().getId() +
                        "/addUser", User.class,
                u -> {
                    Platform.runLater(() -> {
                        if (!this.eventCtrl.getUsers().contains(u)){
                            ParticipantComponent item = new ParticipantComponent();
                            item.setPrimaryText(u.getName());
                            item.setSecondaryText(u.getEmail());
                            item.setValue((Math.random() - 0.5) * 2000);
                            container.getChildren().add(item);
                            this.eventCtrl.addUser(u);
                        }
                    });
                });
    }

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public void addParticipant(){
        mainCtrl.createModal(new ParticipantCreateModal(this.mainCtrl, this, server));
    }

    public void loadContents() {
        setup();
        LinkedList<ParticipantComponent> participants = new LinkedList<>();
        for (User user : getEvent().getUsers()) {
            ParticipantComponent item = new ParticipantComponent();
            item.setPrimaryText(user.getName());
            item.setSecondaryText(user.getEmail());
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
