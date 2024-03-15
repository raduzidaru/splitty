package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.ResourceBundle;

public class StartScreenCtrl implements Initializable {
    private final ServerUtils server;

    private final MainCtrl mainCtrl;

    @FXML
    private Button joinButton;

    @FXML
    private Button createButton;

    @FXML
    private TextField createTextBox;

    @FXML
    private TextField joinTextBox;

    @Inject
    public StartScreenCtrl(ServerUtils server, MainCtrl mainCtrl){
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    public void createEvent(){
        try {
            String inputTitle = createTextBox.getText();
            Event event = server.createEvent(inputTitle);
        } catch (Exception e){
            e.printStackTrace();
        }

    }

    public void joinEvent(){
        try {
            String inputCode = joinTextBox.getText();
            Event event = server.getEventByInviteCode(inputCode);
        } catch (Exception e){ //This needs to be changed to handle the 404 error
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }


}
