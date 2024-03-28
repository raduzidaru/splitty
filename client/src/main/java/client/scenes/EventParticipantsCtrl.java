package client.scenes;

import client.components.ParticipantComponent;
import client.components.ParticipantCreateModal;
import client.utils.ServerUtils;
import commons.Debt;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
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

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public void addParticipant(){
        mainCtrl.createModal(new ParticipantCreateModal(this.mainCtrl, this));
    }

    public void loadContents() {
        LinkedList<ParticipantComponent> participants = new LinkedList<>();
        for (User user : getEvent().getUsers()) {
            ParticipantComponent item = new ParticipantComponent();
            item.setPrimaryText(user.getName());
            item.setSecondaryText(user.getEmail());
            double totalDebt = 0.0;
            for (Expense expense : eventCtrl.getExpenses()) {
                for (Debt debt : expense.getDebts()) {
                    if (debt.getUser().equals(user) && user.equals(expense.getPayer())) {
                        totalDebt += expense.equalSplit();
                    } else if (debt.getUser().equals(user)
                            && !user.equals(expense.getPayer())
                            && !debt.getPaid()) {
                        totalDebt -= expense.equalSplit();
                    }
                }
            }
            item.setValue(totalDebt);
            participants.add(item);
        }
        // Sort according to their value, highest first
        Collections.sort(participants);
        Collections.reverse(participants);
        container.getChildren().setAll(participants);
    }
}
