package client.components;

import client.scenes.MainCtrl;
import client.utils.Currency;
import client.utils.Language;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.util.Callback;

import java.io.IOException;
import java.util.*;

public class ProfileModal extends AnchorPane {
    private final MainCtrl mainCtrl;
    private final ServerUtils server;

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
    private ComboBox<Language> languageBox;
    @FXML
    private Label currencyLabel;
    @FXML
    private ComboBox<Currency> currencyBox;
    @FXML
    private Button saveButton;

    public ProfileModal(MainCtrl mainctrl, ServerUtils server) {
        this.mainCtrl = mainctrl;
        this.server = server;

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
        configureLanguageBox();
        configureCurrencyBox();

        languageBox.getItems().setAll(Language.values());
        currencyBox.getItems().setAll(Currency.values());

        languageBox.setValue(Language.EN);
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

    private void configureLanguageBox() {
        // Add converter to convert Language to cell
        languageBox.setCellFactory(new Callback<ListView<Language>, ListCell<Language>>() {
            @Override
            public ListCell<Language> call(ListView<Language> p) {
                return new ListCell<Language>() {
                    // Create a label for each cell
                    final Label label = new Label();
                    {
                        label.setTextFill(Color.BLACK);
                    }

                    @Override
                    protected void updateItem(Language item, boolean empty) {
                        super.updateItem(item, empty);

                        if (item == null || empty) {
                            setGraphic(null);
                        } else {
                            // When a new language is selected, update the text and image
                            label.textProperty().bind(
                                    mainCtrl.getTranslator().getBinding(item.getTranslationKey()));
                            setGraphic(label);

                            ImageView image = new ImageView(new Image(
                                    "/client/images/lang/" + item.toString().toLowerCase() + ".png"
                            ));
                            image.setFitHeight(18);
                            image.setFitWidth(30);
                            label.setGraphic(image);
                        }
                    }
                };
            }
        });

        // Do the same for the currently selected item
        class IconTextCellClass extends ListCell<Language> {
            @Override
            protected void updateItem(Language item, boolean empty) {
                super.updateItem(item, empty);
                if (item != null) {
                    textProperty().bind(
                            mainCtrl.getTranslator().getBinding(item.getTranslationKey()));

                    ImageView image = new ImageView(new Image(
                            "/client/images/lang/" + item.toString().toLowerCase() + ".png"
                    ));
                    image.setFitHeight(18);
                    image.setFitWidth(30);
                    setGraphic(image);
                    // Position the item nicely
                    setPadding(new Insets(6, -10, 6, 10));
                }
            }
        }
        languageBox.setButtonCell(new IconTextCellClass());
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

        // Update displayed name
        loggedInNameLabel.setText(user.getName());

        // Close modal
        mainCtrl.closeModal();
    }

    public void logout() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logging out");
        alert.setHeaderText("Are you sure you want to log out?");
        alert.setContentText("Any unsaved changes will be discarded.");
        alert.showAndWait().ifPresent(resp -> {
            if (resp.equals(ButtonType.OK)) {
                mainCtrl.showLoginScene();
            }
        });
    }

    public void selectLanguage() {
        mainCtrl.getTranslator().setLanguage(languageBox.getValue());
    }
}
