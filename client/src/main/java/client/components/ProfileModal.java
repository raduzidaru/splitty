package client.components;

import client.scenes.MainCtrl;
import client.utils.ConfigReader;
import client.utils.Currency;
import client.utils.ServerUtils;
import client.utils.Translator;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;

public class ProfileModal extends Modal {
    private final MainCtrl mainCtrl;
    private final ServerUtils server;
    private final ConfigReader configReader;

    @FXML
    private Label headerLabel;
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
    private Button downloadTemplateButton;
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


        Translator translator = mainCtrl.getTranslator();
        headerLabel.textProperty().bind(
                translator.getBinding("profileModal.headerLabel"));
        preferencesLabel.textProperty().bind(
                translator.getBinding("profileModal.preferencesLabel"));
        languageLabel.textProperty().bind(
                translator.getBinding("profileModal.languageLabel"));
        currencyLabel.textProperty().bind(
                translator.getBinding("profileModal.currencyLabel"));
        downloadTemplateButton.textProperty().bind(
                translator.getBinding("profileModal.downloadTemplateButton"));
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

    public void downloadLanguageTemplate() {
        Translator translator = mainCtrl.getTranslator();

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(translator.translate("common.save"));
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Resource Bundle", "*.properties"));
        File file = fileChooser.showSaveDialog(mainCtrl.getPrimaryStage());
        // This also warns the user when you attempt to overwrite

        try {
            Path inPath = Paths.get("client/src/main/resources/messages_en.properties");
            Path outPath = file.toPath();
            System.out.println(inPath.toAbsolutePath());
            System.out.println(outPath.toAbsolutePath());
            Files.copy(inPath, outPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveAndClose() {
        mainCtrl.closeModal();
    }

}
