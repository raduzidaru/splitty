package client.scenes;


import client.utils.ConfigReader;
import client.components.LanguageBox;
import client.utils.Language;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.User;
import jakarta.inject.Inject;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;


public class LoginCtrl implements Initializable {
    private MainCtrl mainCtrl;
    private ServerUtils serverUtils;
    private Translator translator;
    private ConfigReader configReader;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;

    @FXML
    private Label headerLabel;
    @FXML
    private Label usernameLabel;
    @FXML
    private Label passwordLabel;
    @FXML
    private Label requiredLabel;
    @FXML
    private Button loginButton;

    @Inject
    public LoginCtrl(MainCtrl mainCtrl, ServerUtils serverUtils,
                     Translator translator, ConfigReader configReader){
        this.mainCtrl = mainCtrl;
        this.serverUtils = serverUtils;
        this.translator = translator;
        this.configReader = configReader;
    }

    public void setConfig() {
        serverUtils.setServer(configReader.getServerUrl());
        serverUtils.setWsServer(configReader.getWebsocketUrl());
        if ((configReader.getUsername() != null) && !configReader.getUsername().isEmpty()) {
            usernameField.setText(configReader.getUsername());
        }
        String userLanguage = configReader.getLanguage();
        if (userLanguage.equals("dutch")) {
            translator.setLanguage(Language.NL, configReader);
        } else if (userLanguage.equals("english")) {
            translator.setLanguage(Language.EN, configReader);
        } else if (userLanguage.equals("romanian")){
            translator.setLanguage(Language.RO, configReader);
        } else {
            translator.setLanguage(Language.EN, configReader);
            configReader.setLanguage("English");
        }
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        languageBox = new LanguageBox(mainCtrl, configReader);
        languageBoxMarker.getChildren().setAll(languageBox);

        headerLabel.textProperty().bind(translator.getBinding("login.header"));
        usernameLabel.textProperty().bind(translator.getBinding("login.username"));
        passwordLabel.textProperty().bind(translator.getBinding("login.password"));
        requiredLabel.textProperty().bind(translator.getBinding("login.required"));
        loginButton.textProperty().bind(translator.getBinding("login.login"));
    }

    public void login(){
        String username = usernameField.getText();
        String password = passwordField.getText();

        // error
        // no username entered
        if (username.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(translator.translate("login.error.title"));
            alert.setHeaderText(translator.translate("login.error.noUsername.header"));
            alert.setContentText(translator.translate("login.error.noUsername.content"));
            alert.showAndWait();
            return;
        }

        // error
        // password is invalid
        if (!password.isEmpty() && !serverUtils.validatePassword(password)){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(translator.translate("login.error.title"));
            alert.setHeaderText(translator.translate("login.error.wrongPassword.header"));
            alert.setContentText(translator.translate("login.error.wrongPassword.content"));
            alert.showAndWait();
            return;
        }

        // if there is no user with the given name, create a new one
        Alert userAlert = new Alert(Alert.AlertType.INFORMATION);
        User user = serverUtils.getUserByName(username);
        if (user == null) { // null, so we create a new user
            user = serverUtils.createUser(new User(username, ""));
            userAlert.setTitle(translator.translate("login.userCreated.title"));
            userAlert.setHeaderText(translator.translate("login.userCreated.header") + username);
            userAlert.setContentText(translator.translate("login.userCreated.content"));
        } else {
            userAlert.setTitle(translator.translate("login.userFound.title"));
            userAlert.setHeaderText(translator.translate("login.userFound.header") + username);
            userAlert.setContentText(translator.translate("login.userFound.content"));
        }

        userAlert.showAndWait();

        configReader.setUsername(usernameField.getText());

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
