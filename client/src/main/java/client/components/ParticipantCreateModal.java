package client.components;

import client.scenes.EventOverviewCtrl;
import client.scenes.EventParticipantsCtrl;
import client.scenes.MainCtrl;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.BankDetails;
import commons.User;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import org.springframework.messaging.simp.stomp.StompSession;

import java.io.IOException;

public class ParticipantCreateModal extends Modal {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventParticipantsCtrl eventCtrl;
    private final EventOverviewCtrl eventOverviewCtrl;
    private final Translator translator;

    private StompSession.Subscription subscription;

    @FXML
    private TextField nameInput;
    @FXML
    private TextField mailInput;
    @FXML
    private TextField ibanInput;
    @FXML
    private TextField bicInput;

    public ParticipantCreateModal(MainCtrl mainctrl, EventParticipantsCtrl eventCtrl,
                                  ServerUtils server, EventOverviewCtrl eventOverviewCtrl,
                                  Translator translator) {
        this.mainCtrl = mainctrl;
        this.eventCtrl = eventCtrl;
        this.server = server;
        this.eventOverviewCtrl = eventOverviewCtrl;
        this.translator = translator;

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/ParticipantCreateModal.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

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

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(translator.translate("participantModal.confirm.title"));
        alert.setHeaderText(translator.translate("participantModal.confirm.header"));
        alert.showAndWait();

        this.mainCtrl.closeModal();
    }

    @Override
    public void onShow() {
        this.subscription = server.registerForMessage(
                "/topic/" + this.eventCtrl.getEvent().getId() + "/newUser",
                User.class,
                u -> {
                    Platform.runLater(() -> {
                        server.send("/app/" + this.eventCtrl.getEvent().getId() +
                                "/addUser",u.getId());
                    });
                });
    }

    @Override
    public void onClose() {

        if (this.subscription != null) {
            this.subscription.unsubscribe();
            this.subscription = null;
        }
    }
}
