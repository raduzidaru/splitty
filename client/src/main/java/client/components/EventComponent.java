package client.components;

import client.scenes.MainCtrl;
import client.utils.Translator;
import commons.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;

import java.io.IOException;

public class EventComponent extends BasicComponent {
    private MainCtrl mainCtrl;
    private Event event;

    @FXML
    private Label numParticipantsLabel;

    @FXML
    private Label participantsLabel;

    public EventComponent() {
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
    }

    public Event getEvent() {
        return event;
    }

    public EventComponent setEvent(MainCtrl mainCtrl, Event event) {
        this.mainCtrl = mainCtrl;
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
}
