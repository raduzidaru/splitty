package client.scenes;

import com.google.inject.Inject;
import commons.Event;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class InvitationCtrl {
    private MainCtrl mainCtrl;

    @FXML
    private TextArea inviteCodeField;

    private Event event;

    @Inject
    public InvitationCtrl(MainCtrl mainCtrl){
        this.mainCtrl = mainCtrl;
    }

    public void back(){
        try {
            mainCtrl.showEventOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void copy(){
        // TODO copy invite code to user's clipboard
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
