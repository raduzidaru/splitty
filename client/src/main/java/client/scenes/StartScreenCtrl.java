package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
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

    public StartScreenCtrl(ServerUtils server, MainCtrl mainCtrl){
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    public void createEvent(){

    }

    public void joinEvent(){
        try {
            String inputCode = joinTextBox.getText();
            Event event = server.getEventByInviteCode(inputCode);
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }


}
