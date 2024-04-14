package client.scenes;

import client.components.ParticipantComponent;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;

import java.net.URL;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Optional;
import java.util.ResourceBundle;

public class ParticipantDetailsCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    private final Translator translator;
    private User user;
    private double totalPaid;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    @FXML
    private Label name;
    @FXML
    private Label email;
    @FXML
    private Label bankDetails;
    @FXML
    private Label share;

    @FXML
    private Label shareLabel;
    @FXML
    private Label header;
    @FXML
    private Label nameLabel;
    @FXML
    private Label emailLabel;
    @FXML
    private Label bankDetailsLabel;
    @FXML
    private Button backButton;
    @FXML
    private Button removeButton;
    @FXML
    private Button editParticipantButton;

    @Inject
    public ParticipantDetailsCtrl(ServerUtils server,
                                  MainCtrl mainCtrl,
                                  EventOverviewCtrl eventCtrl,
                                  Translator translator) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        header.textProperty().bind(
                translator.getBinding("participantDetails.header"));
        nameLabel.textProperty().bind(
                translator.getBinding("participantDetails.name"));
        emailLabel.textProperty().bind(
                translator.getBinding("participantDetails.email"));
        bankDetailsLabel.textProperty().bind(
                translator.getBinding("participantDetails.bankDetails"));
        backButton.textProperty().bind(
                translator.getBinding("common.back"));
        removeButton.textProperty().bind(
                translator.getBinding("common.remove"));
        shareLabel.textProperty().bind(
                translator.getBinding("participantDetails.share"));
        editParticipantButton.textProperty().bind(
                translator.getBinding("common.edit"));
    }

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public void loadContents(User user) {
        this.name.setText(user.getName());
        this.email.setText(user.getEmail());
        if (user.getBankDetails() != null) {
            this.bankDetails.textProperty().unbind();
            this.bankDetails.setText(user.getBankDetails().toString());
        } else {
            this.bankDetails.textProperty().bind(
                    translator.getBinding("participantDetails.bankDetails.unavailable"));
        }
        this.user = user;
        double result = 0.0;
        for (Expense e: eventCtrl.getExpenses()){
            if (e.getPayer().equals(user)) {
                result += e.getAmount();
            }
        }
        String formattedResult;
        if (eventCtrl.getTotalAmount() == 0){
            formattedResult = String.format("%.2f", 0.0);
            share.setText(String.valueOf(formattedResult) + "%");
        } else {
            result = (result / eventCtrl.getTotalAmount()) * 100;
            formattedResult = String.format("%.2f", result);
            share.setText(String.valueOf(formattedResult) + "%");
        }
    }

    public void back(){
        try {
            mainCtrl.showEventOverview(getEvent());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeUser() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle(translator.translate("participantDetails.confirm.title"));
        confirm.setContentText(translator.translate("participantDetails.confirm.content"));
        Optional<ButtonType> confirmButton = confirm.showAndWait();

        if (confirmButton.isPresent() && confirmButton.get() == ButtonType.OK) {

            server.send("/app/" + getEvent().getId() + "/removeUser", user.getId());
            mainCtrl.showEventOverview(getEvent());
        }
    }

    public void editParticipant() {
        mainCtrl.editParticipant(getEvent(), user);
    }

    public void setup(){
        server.registerForMessage("/topic/" + this.eventCtrl.getEvent().getId() +
                        "/editUser", User.class,
                u -> {
                    Platform.runLater(() -> {
                        loadContents(u);
                    });
                });
    }
}
