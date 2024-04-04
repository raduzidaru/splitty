package client.components;

import client.scenes.EventOverviewCtrl;
import client.scenes.EventParticipantsCtrl;
import client.scenes.MainCtrl;
import client.utils.ServerUtils;
import commons.BankDetails;
import commons.User;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class ParticipantCreateModal extends AnchorPane {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventParticipantsCtrl eventCtrl;
    private final EventOverviewCtrl eventOverviewCtrl;

    @FXML
    private TextField nameInput;
    @FXML
    private TextField mailInput;
    @FXML
    private TextField ibanInput;
    @FXML
    private TextField bicInput;

    public ParticipantCreateModal(MainCtrl mainctrl, EventParticipantsCtrl eventCtrl,
                                  ServerUtils server, EventOverviewCtrl eventOverviewCtrl) {
        this.mainCtrl = mainctrl;
        this.eventCtrl = eventCtrl;
        this.server = server;
        this.eventOverviewCtrl = eventOverviewCtrl;

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/ParticipantCreateModal.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        server.registerForMessage("/topic/" + this.eventCtrl.getEvent().getId() + "/newUser",
                User.class,
                u -> {
                    Platform.runLater(() -> {
                        server.send("/app/" + this.eventCtrl.getEvent().getId() +
                                "/addUser",u.getId());
                    });
                });

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public void submit() {
        User user = new User(nameInput.getText(), mailInput.getText());
        eventOverviewCtrl.updateUsers(user);
        BankDetails bankDetails = new BankDetails(
                user.getName(), ibanInput.getText(), bicInput.getText());
        user.setBankDetails(bankDetails);
        System.out.println(user);
        server.send("/app/" + this.eventCtrl.getEvent().getId() + "/newUser",user);
        this.mainCtrl.closeModal();
    }
}
