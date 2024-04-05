package client.scenes;

import client.components.LanguageBox;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.User;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginCtrl implements Initializable {
    private MainCtrl mainCtrl;
    private ServerUtils serverUtils;
    private Translator translator;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;

    @Inject
    public LoginCtrl(
            MainCtrl mainCtrl,
            ServerUtils serverUtils,
            Translator translator
    ) {
        this.mainCtrl = mainCtrl;
        this.serverUtils = serverUtils;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        languageBox = new LanguageBox(mainCtrl);
        languageBoxMarker.getChildren().setAll(languageBox);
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
        if (user == null) { // null, so we create a new user
            user = serverUtils.createUser(new User(username, ""));
            userAlert.setTitle("New user created");
            userAlert.setHeaderText("Welcome, " + username);
            userAlert.setContentText("We have created a new user with the given username");
        } else {
            userAlert.setTitle("User found");
            userAlert.setHeaderText("Welcome back, " + username);
            userAlert.setContentText("We have found a user with the same username");
        }

        userAlert.showAndWait();

        boolean isAdmin = !password.isEmpty();

        mainCtrl.setUser(user);
        mainCtrl.setIsAdmin(isAdmin);

        // normal non-admin user
        if (isAdmin){
            System.out.println("Hello admin!");
        }

        mainCtrl.showStartScreen();
    }
}
