package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StatisticsCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    double totalCostDouble;

    @FXML
    private Label totalCost;

    @Inject
    public StatisticsCtrl(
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

    public void loadContents() {
        totalCostDouble = 0;
        for (Expense e : eventCtrl.getExpenses()){
            totalCostDouble += e.getAmount();
        }
        totalCost.setText(String.valueOf(totalCostDouble));
        server.registerForMessage("/topic/" + this.getEvent().getId() + "/expenses", Expense.class,
                e -> {
                    Platform.runLater(() -> {
                        if (!this.eventCtrl.getExpenses().contains(e)) {
                            totalCostDouble += e.getAmount();
                            totalCost.setText(String.valueOf(totalCostDouble));
                        }
                    });
                });
    }
}
