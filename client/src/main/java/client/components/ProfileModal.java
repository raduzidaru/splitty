package client.components;

import client.scenes.MainCtrl;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.List;

public class ProfileModal extends AnchorPane {
    private final MainCtrl mainCtrl;
    private final String[] LANGUAGES = { "English", "Nederlands" };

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
    private ComboBox<Label> languageBox;
    @FXML
    private Label currencyLabel;
    @FXML
    private ComboBox<Label> currencyBox;
    @FXML
    private Button saveButton;

    public ProfileModal(MainCtrl mainctrl) {
        this.mainCtrl = mainctrl;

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
        languageBox.getItems().setAll(List.of(

        ));
    }
}
