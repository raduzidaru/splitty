package client.scenes;


import client.utils.ConfigReader;
import client.components.LanguageBox;
import client.utils.Language;
import client.utils.ServerUtils;
import client.utils.Translator;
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
    private PasswordField passwordField;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;

    @FXML
    private Label headerLabel;

    @FXML
    private Label passwordLabel;

    @FXML
    private Button loginButton;

    @FXML
    private Label details1;
    @FXML
    private Label details2;
    @FXML
    private Label details3;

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
        passwordLabel.textProperty().bind(translator.getBinding("login.password"));
        loginButton.textProperty().bind(translator.getBinding("login.login"));
        details1.textProperty().bind(translator.getBinding("login.details1"));
        details2.textProperty().bind(translator.getBinding("login.details2"));
        details3.textProperty().bind(translator.getBinding("login.details3"));
    }

    public void login(){
        String password = passwordField.getText();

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


        boolean isAdmin = !password.isEmpty();

        mainCtrl.setIsAdmin(isAdmin);

        // normal non-admin user
        if (isAdmin){
            System.out.println("Hello admin!");
        }

        mainCtrl.showStartScreen();
    }
}
