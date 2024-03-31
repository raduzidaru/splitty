package client.components;

import client.scenes.MainCtrl;
import commons.*;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

public class EventComponent extends BasicComponent {
    private Event event;
    private final MainCtrl mainCtrl;

    public EventComponent(MainCtrl mainCtrl) {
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
    }

    public Event getEvent() {
        return event;
    }

    public EventComponent setEvent(Event event) {
        this.event = event;
        setPrimaryText(event.getTitle());
        setSecondaryText(event.getUsers().size() + " participants");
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
