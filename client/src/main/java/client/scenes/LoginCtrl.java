package client.scenes;

import client.utils.ServerUtils;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginCtrl {
    private MainCtrl mainCtrl;
    private ServerUtils serverUtils;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @Inject
    public LoginCtrl(MainCtrl mainCtrl, ServerUtils serverUtils){
        this.mainCtrl = mainCtrl;
        this.serverUtils = serverUtils;
    }

    public void login(){
        String username = usernameField.getText();
        String password = passwordField.getText();
        // no username entered
        if(username.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error with input");
            alert.setHeaderText("No username entered");
            alert.setContentText("Please enter a username in order to log in");
            alert.showAndWait();
            return;
        }

        // normal non-admin user
        if(password.isEmpty()){
            mainCtrl.showStartScreen();
            return;
        }

        if(!serverUtils.validatePassword(password)){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error with input");
            alert.setHeaderText("Password is incorrect");
            alert.setContentText("Please do not try to hack us");
            alert.showAndWait();
            return;
        }

        // TODO make an actual admin page
        System.out.println("Hello admin!");
    }
}
