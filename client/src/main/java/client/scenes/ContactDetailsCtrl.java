package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Locale;
import java.util.ResourceBundle;

public class ContactDetailsCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;

    private Event event;

    @FXML
    private TextField bicTextBox;

    @FXML
    private Button createButton;

    @FXML
    private TextField emailTextBox;

    @FXML
    private TextField ibanTextBox;

    @FXML
    private Button cancelButton;

    @FXML
    private TextField nameTextBox;

    @FXML
    private Label createNewParticipantLabel;

    @FXML
    private Label nameLabel;

    @Inject
    public ContactDetailsCtrl(ServerUtils server, MainCtrl mainCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    @FXML
    void abortView() {
        try {
            mainCtrl.showEventOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void saveParticipant() {
        // TODO: Save participant
    }

    public void setEventData(Event event) {
        this.event = event;
    }

    public void translatePageToDutch(){
        ResourceBundle bundle = ResourceBundle.getBundle("messages", new Locale("nl", "NL"));

        createNewParticipantLabel.setText(bundle.getString("create.participant.label"));
        nameLabel.setText(bundle.getString("contact.details.name.label"));
        createButton.setText(bundle.getString("create.button.text"));
        cancelButton.setText(bundle.getString("cancel.button.text"));
    }
}
