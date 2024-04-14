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
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedList;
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

    @FXML
    private TextField inviteField;

    @FXML
    private Button copyInviteButton;

    @FXML
    private Button generateNewCodeButton;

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
        generateNewCodeButton.textProperty().bind(
                translator.getBinding("eventParticipants.newCode"));
        copyInviteButton.textProperty().bind(
                translator.getBinding("common.copy"));
        addEditParticipantButton.textProperty().bind(
                translator.getBinding("eventParticipants.addParticipantButton"));
        searchBar.promptTextProperty().bind(
                translator.getBinding("common.searchBar.prompt"));
    }

    public void setup() {
        server.registerForMessage("/topic/" + this.eventCtrl.getEvent().getId() +
                        "/addUser", User.class,
                u -> {
                    Platform.runLater(() -> {
                        if (!this.eventCtrl.getUsers().contains(u)){
                            ParticipantComponent item = new ParticipantComponent();
                            item.setUser(mainCtrl, eventCtrl, u);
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
                    this.eventCtrl.removeUser(u);
                });
        server.registerForMessage("/topic/invite", Event.class,
                e -> {
                    Platform.runLater(() -> {
                        inviteField.setText(e.getInviteCode());
                    });
                });
        server.registerForMessage("/topic/" + this.eventCtrl.getEvent().getId() +
                        "/editUser", User.class,
                u -> {
                    Platform.runLater(() -> {
                        Iterator<Node> iterator = container.getChildren().iterator();
                        while (iterator.hasNext()) {
                            Node node = iterator.next();
                            ParticipantComponent participantComponent =
                                    (ParticipantComponent) node;
                            if (participantComponent.getUser().getId().equals(u.getId())) {
                                iterator.remove();
                            }
                        }
                        ParticipantComponent item = new ParticipantComponent();
                        item.setUser(mainCtrl, eventCtrl, u);
                        container.getChildren().add(item);

                    });
                    eventCtrl.removeUserById(u.getId());
                    eventCtrl.addUser(u);
                });
    }

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public void addParticipant(){
        mainCtrl.createModal(new ParticipantCreateModal(this.mainCtrl,
                this, server, eventCtrl, translator));
    }

    public void loadContents() {
        inviteField.setText(eventCtrl.getEvent().getInviteCode());
        setup();
        LinkedList<ParticipantComponent> participants = new LinkedList<>();
        for (User user : getEvent().getUsers()) {
            ParticipantComponent item = new ParticipantComponent();
            item.setUser(mainCtrl, eventCtrl, user);
            participants.add(item);
        }
        // Sort according to their value, highest first
        Collections.sort(participants);
        Collections.reverse(participants);
        container.getChildren().setAll(participants);
    }

    public void copy(){
        Clipboard clipboard = Clipboard.getSystemClipboard();
        ClipboardContent content = new ClipboardContent();
        content.putString(inviteField.getText());
        clipboard.setContent(content);

        // this alert should be made better
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(translator.translate("eventParticipants.codeCopied"));
        alert.show();
    }

    public void generateNewCode(){
        server.send("/app/invite",eventCtrl.getEvent().getId());
    }
}
