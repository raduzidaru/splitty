package client.scenes;

import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class ContactDetailsCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final Translator translator;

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
    public ContactDetailsCtrl(ServerUtils server, MainCtrl mainCtrl, Translator translator) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.translator = translator;
    }

    @Override
    public void initialize(URL url, ResourceBundle resources) {
        createNewParticipantLabel.textProperty().bind(
                translator.getBinding("create.participant.label"));
        nameLabel.textProperty().bind(translator.getBinding("contact.details.name.label"));
        createButton.textProperty().bind(translator.getBinding("create.button.text"));
        cancelButton.textProperty().bind(translator.getBinding("cancel.button.text"));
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

    public void setChildrenLanguage(Locale locale){
        translator.setLocale(locale);
    }
}
