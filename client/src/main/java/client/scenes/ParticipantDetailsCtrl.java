package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.User;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.Label;


public class ParticipantDetailsCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private Event event;

    @FXML
    private Label name;
    @FXML
    private Label email;
    @FXML
    private Label bankDetails;


    @Inject
    public ParticipantDetailsCtrl(ServerUtils server, MainCtrl mainCtrl, Event event) {
        this.server = server;
        this.mainCtrl = mainCtrl;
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
    }

    public void back(){
        try {
            mainCtrl.showEventOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
