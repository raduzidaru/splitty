package client.scenes;

import client.utils.ServerUtils;
import commons.User;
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

        // error
        // no username entered
        if (username.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error with input");
            alert.setHeaderText("No username entered");
            alert.setContentText("Please enter a username in order to log in");
            alert.showAndWait();
            return;
        }

        // error
        // password is invalid
        if (!password.isEmpty() && !serverUtils.validatePassword(password)){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error with input");
            alert.setHeaderText("Password is incorrect");
            alert.setContentText("Please do not try to hack us");
            alert.showAndWait();
            return;
        }

        // if there is no user with the given name, create a new one
        Alert userAlert = new Alert(Alert.AlertType.INFORMATION);
        User user = serverUtils.getUserByName(username);
        if (user == null){ // null, so we create a new user
            serverUtils.createUser(new User(username, ""));
            userAlert.setTitle("New user created");
            userAlert.setHeaderText("Welcome, " + username);
            userAlert.setContentText("We have created a new user with the given username");
        } else {
            userAlert.setTitle("User found");
            userAlert.setHeaderText("Welcome back, " + username);
            userAlert.setContentText("We have found a user with the same username");
        }

        userAlert.showAndWait();

        // normal non-admin user
        if (password.isEmpty()){
            // if there is no user with the given name, create a new one
            mainCtrl.showStartScreen();
            return;
        }

        // signed in as admin
        // TODO make an actual admin page (maybe?)
        System.out.println("Hello admin!");
        // for now, just give the normal start screen
        mainCtrl.showStartScreen();
    }
}
