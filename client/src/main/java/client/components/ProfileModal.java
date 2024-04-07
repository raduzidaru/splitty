package client.components;

import client.scenes.MainCtrl;
import client.utils.ConfigReader;
import client.utils.Currency;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.io.IOException;

public class ProfileModal extends AnchorPane {
    private final MainCtrl mainCtrl;
    private final ServerUtils server;
    private final ConfigReader configReader;

    @FXML
    private Label headerLabel;
    @FXML
    private Button logoutButton;
    @FXML
    private Label loggedInAsLabel;
    @FXML
    private Label loggedInNameLabel;
    @FXML
    private Label detailsLabel;
    @FXML
    private Label usernameLabel;
    @FXML
    private TextField usernameInput;
    @FXML
    private Label emailLabel;
    @FXML
    private TextField emailInput;
    @FXML
    private Label preferencesLabel;
    @FXML
    private Label languageLabel;
    @FXML
    private AnchorPane languageBoxMarker;
    @FXML
    private Label currencyLabel;
    @FXML
    private ComboBox<Currency> currencyBox;
    @FXML
    private Button saveButton;
    private LanguageBox languageBox;

    public ProfileModal(MainCtrl mainctrl, ServerUtils server, ConfigReader configReader) {
        this.mainCtrl = mainctrl;
        this.server = server;
        this.configReader = configReader;

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/ProfileModal.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        initialize();
    }

    private void initialize() {
        languageBox = new LanguageBox(mainCtrl, configReader);
        this.languageBoxMarker.getChildren().setAll(languageBox);

        configureCurrencyBox();

        currencyBox.getItems().setAll(Currency.values());

        currencyBox.setValue(Currency.EUR);

        User user = mainCtrl.getUser();
        loggedInNameLabel.setText(user.getName());
        usernameInput.setText(user.getName());
        emailInput.setText(user.getEmail());

        Translator translator = mainCtrl.getTranslator();
        headerLabel.textProperty().bind(
                translator.getBinding("profileModal.headerLabel"));
        logoutButton.textProperty().bind(
                translator.getBinding("profileModal.logoutButton"));
        loggedInAsLabel.textProperty().bind(
                translator.getBinding("profileModal.loggedInAsLabel"));
        detailsLabel.textProperty().bind(
                translator.getBinding("profileModal.detailsLabel"));
        usernameLabel.textProperty().bind(
                translator.getBinding("profileModal.usernameLabel"));
        usernameInput.promptTextProperty().bind(
                translator.getBinding("profileModal.usernameInput"));
        emailLabel.textProperty().bind(
                translator.getBinding("profileModal.emailLabel"));
        emailInput.promptTextProperty().bind(
                translator.getBinding("profileModal.emailInput"));
        preferencesLabel.textProperty().bind(
                translator.getBinding("profileModal.preferencesLabel"));
        languageLabel.textProperty().bind(
                translator.getBinding("profileModal.languageLabel"));
        currencyLabel.textProperty().bind(
                translator.getBinding("profileModal.currencyLabel"));
        saveButton.textProperty().bind(
                translator.getBinding("profileModal.saveButton"));
    }

    private void configureCurrencyBox() {
        currencyBox.setCellFactory(p  -> {
            final Label label = new Label();
            {
                label.setTextFill(Color.BLACK);
            }
            return new ListCell<>() {
                @Override protected void updateItem(Currency item, boolean empty) {
                    super.updateItem(item, empty);

                    if (item == null || empty) {
                        setGraphic(null);
                    } else {
                        label.setText(item.toString());
                        setGraphic(label);
                    }
                }
            };
        });
    }

    public void saveAndClose() {
        // Save changes
        User user = mainCtrl.getUser();
        user.setName(usernameInput.getText());
        user.setEmail(emailInput.getText());
        server.saveUser(mainCtrl.getUser());

        configReader.setUsername(usernameInput.getText());

        // Update displayed name
        loggedInNameLabel.setText(user.getName());

        // Close modal
        mainCtrl.closeModal();
    }

    public void logout() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        Translator translator = mainCtrl.getTranslator();
        alert.setTitle(translator.translate("profileModal.logout.title"));
        alert.setHeaderText(translator.translate("profileModal.logout.header"));
        alert.setContentText(translator.translate("profileModal.logout.content"));
        alert.showAndWait().ifPresent(resp -> {
            if (resp.equals(ButtonType.OK)) {
                mainCtrl.showLoginScene();
            }
        });
    }

}
