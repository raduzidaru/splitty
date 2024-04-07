package client.components;

import client.scenes.MainCtrl;
import client.utils.ServerUtils;
import commons.*;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.effect.Reflection;
import javafx.scene.shape.Rectangle;

import java.io.IOException;

public class EventComponent extends BasicComponent {
    private Event event;
    private final MainCtrl mainCtrl;

    @FXML
    private Button deleteButton;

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

    public void delete(){
        System.out.println("you deleted this event haha jk");
    }
}
