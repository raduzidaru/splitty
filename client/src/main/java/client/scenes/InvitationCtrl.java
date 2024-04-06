package client.scenes;

import client.utils.ServerUtils;
import client.utils.Translator;
import com.google.inject.Inject;
import commons.Event;
import commons.User;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;

import java.net.URL;
import java.util.HashSet;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Set;

public class InvitationCtrl implements Initializable {
    private final MainCtrl mainCtrl;
    private final ServerUtils server;
    private final Translator translator;

    @FXML
    private TextArea inviteCodeField;

    @FXML
    private Label inviteCodeLabel;

    @FXML
    private Button sendInviteCodeButton;

    @FXML
    private Button copyButton;

    @FXML
    private Button generateNewInviteCodeButton;

    @FXML
    private Button backButton;

    private Event event;

    @Inject
    public InvitationCtrl(MainCtrl mainCtrl, ServerUtils server, Translator translator){
        this.mainCtrl = mainCtrl;
        this.server = server;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        backButton.textProperty().bind(
                translator.getBinding("invite.back.button"));
        generateNewInviteCodeButton.textProperty().bind(
                translator.getBinding("invite.generateNewInviteCode.button"));
        copyButton.textProperty().bind(
                translator.getBinding("invite.copy.button"));
        sendInviteCodeButton.textProperty().bind(
                translator.getBinding("invite.sendInviteCode.button"));
        inviteCodeLabel.textProperty().bind(
                translator.getBinding("invite.inviteCode.label"));
    }

    public void back(){
        try {
            mainCtrl.showEventOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // copy invite code to user clipboard
    public void copy(){
        Clipboard clipboard = Clipboard.getSystemClipboard();
        ClipboardContent content = new ClipboardContent();
        content.putString(event.getInviteCode());
        clipboard.setContent(content);

        // this alert should be made better
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Code copied to clipboard");
        alert.show();
    }

    public void generateNewInviteCode(){
        Event e = server.resetInviteCode(event.getId());
        this.setEvent(e);
    }

    public void sendInviteCode(){
        Set<String> email = new HashSet<>();
        for (User u: event.getUsers()){
            email.add(u.getEmail());
        }

        email.remove(null);
        // TODO sent invite code to all participants' email addresses
    }

    public void setEvent(Event event){
        this.event = event;
        inviteCodeField.setText(event.getInviteCode());
    }

    public void setChildrenLanguage(Locale locale){
        translator.setLocale(locale);
    }
}
