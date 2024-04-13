package client.scenes;

import client.utils.ServerUtils;
import client.utils.Translator;
import commons.BankDetails;
import commons.Event;
import commons.User;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class ParticipantOverviewCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    private final Translator translator;
    private Event event;
    private User user;
    @FXML
    private Label titleLabel;
    @FXML
    private Label usernameLabel;
    @FXML
    private TextField usernameTextBox;
    @FXML
    private Label emailLabel;
    @FXML
    private TextField emailTextBox;
    @FXML
    private Button editButton;
    @FXML
    private Button abortButton;
    @FXML
    private Label bicLabel;
    @FXML
    private TextField bicTextBox;
    @FXML
    private Label ibanLabel;
    @FXML
    private TextField ibanTextBox;
    @FXML
    private Label holderLabel;
    @FXML
    private TextField holderTextBox;



    @Inject
    public ParticipantOverviewCtrl(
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
        abortButton.textProperty().bind(
                translator.getBinding("common.cancel"));
        editButton.textProperty().bind(
                translator.getBinding("common.edit"));
        titleLabel.textProperty().bind(
                translator.getBinding("participantOverview.title"));
        usernameLabel.textProperty().bind(
                translator.getBinding("participantOverview.name"));
        emailLabel.textProperty().bind(
                translator.getBinding("participantOverview.email"));
        holderLabel.textProperty().bind(
                translator.getBinding("participantOverview.holder"));
    }

    public void setEventData(Event event, User user) {
        this.event = event;
        this.user = user;

        usernameTextBox.setText(user.getName());
        emailTextBox.setText(user.getEmail());
        BankDetails bankDetails = user.getBankDetails();
        if (bankDetails != null) {
            if (bankDetails.getAccountHolder() != null) {
                holderTextBox.setText(bankDetails.getAccountHolder());
            }
            if (bankDetails.getIban() != null) {
                ibanTextBox.setText(bankDetails.getIban());
            }
            if (bankDetails.getBic() != null) {
                bicTextBox.setText(bankDetails.getBic());
            }
        }
    }

    public boolean emptyChecks() {
        boolean stop = false;
        String newUsername = usernameTextBox.getText();
        String newEmail = emailTextBox.getText();

        if (newUsername.isEmpty()) {
            editParticipantAlert("participantOverview.error.nameRequired");
            stop = true;
        }
        if (newEmail.isEmpty()) {
            editParticipantAlert("participantOverview.error.emailRequired");
            stop = true;
        }
        if ((!bicTextBox.getText().isEmpty()
                && ibanTextBox.getText().isEmpty()) || (bicTextBox.getText().isEmpty()
                && !ibanTextBox.getText().isEmpty())){
            editParticipantAlert("participantOverview.error.partialBank");
            stop = true;
        }
        return stop;
    }

    public void editParticipant(){

        if (emptyChecks()) { return; }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle(translator.translate("participantOverview.confirm.title"));
        confirm.setContentText(translator.translate("participantOverview.confirm.content"));
        Optional<ButtonType> confirmButton = confirm.showAndWait();

        if (confirmButton.isPresent() && confirmButton.get() == ButtonType.OK) {
            // Editing existing participant
            if (!holderTextBox.getText().isEmpty()
                    && !bicTextBox.getText().isEmpty()
                    && !ibanTextBox.getText().isEmpty()) {
                BankDetails bankDetails = new BankDetails(holderTextBox.getText(),
                        ibanTextBox.getText(),
                        bicTextBox.getText());
                user.setBankDetails(bankDetails);
            } else if (!bicTextBox.getText().isEmpty()
                    && !ibanTextBox.getText().isEmpty()) {
                BankDetails bankDetails = new BankDetails(user.getName(), null, null);
                user.setBankDetails(bankDetails);
            }
            user.setName(usernameTextBox.getText());
            user.setEmail(usernameTextBox.getText());
            server.editUser(user.getId(), user);
            mainCtrl.showEventOverview(event);
        } else {
            mainCtrl.showParticipantDetails(user);
        }
    }

    public void abortButtonClicked(){
        mainCtrl.showParticipantDetails(user);
    }

    private void editParticipantAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(translator.translate("participantOverview.error.title"));
        alert.setHeaderText(null);
        alert.setContentText(translator.translate(message));
        alert.showAndWait();
    }
}
