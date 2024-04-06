package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.User;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;

import java.util.Optional;


public class ParticipantDetailsCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    private Event event;
    private User user;

    @FXML
    private Label name;
    @FXML
    private Label email;
    @FXML
    private Label bankDetails;


    @Inject
    public ParticipantDetailsCtrl(ServerUtils server,
                                  MainCtrl mainCtrl,
                                  Event event,
                                  EventOverviewCtrl eventCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
    }

    public void loadContents(User user, Event event) {
        this.name.setText(user.getName());
        this.email.setText(user.getEmail());
        if (user.getBankDetails() != null) {
            this.bankDetails.setText(user.getBankDetails().toString());
        } else {
            this.bankDetails.setText("Not available");
        }
        this.event = event;
        this.user = user;
    }

    public void back(){
        try {
            mainCtrl.showEventOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeUser() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm removal");
        confirm.setContentText("Are you sure you want to remove this participant?");
        Optional<ButtonType> confirmButton = confirm.showAndWait();

        if (confirmButton.isPresent() && confirmButton.get() == ButtonType.OK) {

            server.send("/app/" + eventCtrl.getEvent().getId() + "/removeUser",user.getId());
            mainCtrl.showEventOverview(eventCtrl.getEvent());
        } else {
            mainCtrl.showParticipantDetails(user,event);
        }
    }

}
