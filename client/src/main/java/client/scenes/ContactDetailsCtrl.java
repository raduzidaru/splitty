package client.scenes;

import client.utils.ServerUtils;
import jakarta.inject.Inject;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class ContactDetailsCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;

    @FXML
    private TextField bicTextBox;

    @FXML
    private Button createButton;

    @FXML
    private TextField emailTextBox;

    @FXML
    private TextField ibanTextBox;

    @FXML
    private Button joinButton;

    @FXML
    private TextField nameTextBox;

    @Inject
    public ContactDetailsCtrl(ServerUtils server, MainCtrl mainCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    @FXML
    void abortView(ActionEvent event) {
        try {
            // TODO: Go back to event
            mainCtrl.showStartScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void saveParticipant(ActionEvent event) {
        // TODO: Save participant
    }
}
