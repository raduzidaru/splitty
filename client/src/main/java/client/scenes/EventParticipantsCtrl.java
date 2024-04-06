package client.scenes;

import client.components.ParticipantComponent;
import client.components.ParticipantCreateModal;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.User;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Iterator;

public class EventParticipantsCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    private final Translator translator;

    @FXML
    private VBox container;

    @FXML
    private Button addEditParticipantButton;

    @FXML
    private TextField searchBar;

    @Inject
    public EventParticipantsCtrl(
            ServerUtils server,
            MainCtrl mainCtrl,
            EventOverviewCtrl eventCtrl,
            Translator translator
    ) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        addEditParticipantButton.textProperty().bind(
                translator.getBinding("add.edit.participant.button.text"));
        searchBar.promptTextProperty().bind(
                translator.getBinding("event.participants.search.placeholder"));
    }

    public void setup() {
        server.registerForMessage("/topic/" + this.eventCtrl.getEvent().getId() +
                        "/addUser", User.class,
                u -> {
                    Platform.runLater(() -> {
                        if (!this.eventCtrl.getUsers().contains(u)){
                            ParticipantComponent item =
                                    new ParticipantComponent(mainCtrl,eventCtrl);
                            item.setPrimaryText(u.getName());
                            item.setSecondaryText(u.getEmail());
                            item.setValue((Math.random() - 0.5) * 2000);
                            item.setEvent(eventCtrl.getEvent());
                            container.getChildren().add(item);
                            this.eventCtrl.addUser(u);
                        }
                    });
                });

        server.registerForMessage("/topic/" + this.eventCtrl.getEvent().getId() +
                        "/removeUser", User.class,
                u -> {
                    Platform.runLater(() -> {
                        Iterator<Node> iterator = container.getChildren().iterator();
                        while (iterator.hasNext()) {
                            Node node = iterator.next();
                            ParticipantComponent participantComponent = (ParticipantComponent) node;
                            if (participantComponent.getUser().equals(u)) {
                                iterator.remove();
                                break;
                            }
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
            ParticipantComponent item = new ParticipantComponent(mainCtrl, eventCtrl);
            item.setPrimaryText(user.getName());
            item.setSecondaryText(user.getEmail());
            item.setBankDetails(user.getBankDetails());
            item.setEvent(eventCtrl.getEvent());
            item.setValue(item.setBalance(user));
            item.setUser(user);
            participants.add(item);
        }
        // Sort according to their value, highest first
        Collections.sort(participants);
        Collections.reverse(participants);
        container.getChildren().setAll(participants);
    }

    public void setChildrenLanguage(Locale locale){
        translator.setLocale(locale);
    }
}
