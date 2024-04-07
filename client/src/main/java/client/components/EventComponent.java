package client.components;

import client.scenes.MainCtrl;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.IOException;

public class EventComponent extends BasicComponent {
    private MainCtrl mainCtrl;
    private Event event;
    private final ServerUtils server;

    @FXML
    private Button deleteButton;

    @FXML
    private Label numParticipantsLabel;

    @FXML
    private Label participantsLabel;

    public EventComponent(MainCtrl mainCtrl, ServerUtils server) {
        this.server = server;
        this.mainCtrl = mainCtrl;

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/EventComponent.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        initialize();

        deleteButton.setOnAction((event) -> delete());
        if (!mainCtrl.getIsAdmin()){
            deleteButton.disarm();
            deleteButton.toBack();
            deleteButton.setText("");
        }
    }

    public Event getEvent() {
        return event;
    }

    public EventComponent setEvent(Event event) {
        this.event = event;

        setPrimaryText(event.getTitle());
        numParticipantsLabel.setText(String.valueOf(event.getUsers().size()));

        Translator translator = mainCtrl.getTranslator();
        participantsLabel.textProperty().bind(translator.getBinding("eventComponent.participants"));
        return this;
    }

    public void onClick() {
        try {
            mainCtrl.showEventOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(){
        System.out.println("you deleted this event haha");
        server.deleteEvent(event.getId());
    }
}
