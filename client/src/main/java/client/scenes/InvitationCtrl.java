package client.scenes;

import client.utils.ServerUtils;
import com.google.inject.Inject;
import commons.Event;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;

public class InvitationCtrl {
    private MainCtrl mainCtrl;
    private ServerUtils server;

    @FXML
    private TextArea inviteCodeField;

    private Event event;

    @Inject
    public InvitationCtrl(MainCtrl mainCtrl, ServerUtils server){
        this.mainCtrl = mainCtrl;
        this.server = server;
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
    }

    public void generateNewInviteCode(){
        event.generateNewInviteCode(8);
        inviteCodeField.setText(event.getInviteCode());
    }

    public void sendInviteCode(){
        // TODO sent invite code to all participants' email addresses
    }

    public void setEvent(Event event){
        this.event = event;
        inviteCodeField.setText(event.getInviteCode());
    }
}
