package client.scenes;

import client.components.ParticipantComponent;
import client.utils.ServerUtils;
import commons.Event;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class EventExpensesCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;

    @FXML
    private VBox container;

    @Inject
    public EventExpensesCtrl(ServerUtils server, MainCtrl mainCtrl, EventOverviewCtrl eventCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
    }

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public void addExpense(){
        // TODO
    }

    public void loadContents() {
        container.getChildren().setAll(
            new ParticipantComponent()
                .setPrimaryText("Train Tickets")
                .setSecondaryText("Paid by Tim Raaymakers")
                .setValue(18.99),
            new ParticipantComponent()
                .setPrimaryText("Hamborgur")
                .setSecondaryText("Paid by you")
                .setValue(8.49)
        );
    }
}
