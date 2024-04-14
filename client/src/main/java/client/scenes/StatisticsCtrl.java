package client.scenes;

import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.Expense;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class StatisticsCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    private final Translator translator;
    private double totalCostDouble;

    @FXML
    private Label totalCost;
    @FXML
    private Label totalCostLabel;

    @Inject
    public StatisticsCtrl(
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
        totalCostLabel.textProperty().bind(translator.getBinding("statistics.totalCost"));
    }

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public double getTotalCostDouble() {
        return totalCostDouble;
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
                        totalCostDouble = 0;
                        if (!eventCtrl.getExpenses().contains(e)) {
                            totalCostDouble += e.getAmount();
                        }
                        for (Expense ex : eventCtrl.getExpenses()){
                            totalCostDouble += ex.getAmount();
                        }
                        totalCost.setText(String.valueOf(totalCostDouble));
                    });
                });
        server.registerForMessage("/topic/" + this.getEvent().getId() + "/deleteExpense",
                Expense.class,
                e -> {
                    Platform.runLater(() -> {
                        totalCostDouble = 0;
                        for (Expense ex : eventCtrl.getExpenses()){
                            totalCostDouble += ex.getAmount();
                        }
                        if (eventCtrl.getExpenses().contains(e)){
                            totalCostDouble -= e.getAmount();
                        }
                        totalCost.setText(String.valueOf(totalCostDouble));
                    });
                });
    }
}
