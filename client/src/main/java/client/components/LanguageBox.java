package client.components;

import client.scenes.MainCtrl;
import client.utils.ConfigReader;
import client.utils.Language;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.util.Callback;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;

public class LanguageBox extends AnchorPane implements PropertyChangeListener {
    private final MainCtrl mainCtrl;
    private final ConfigReader configReader;

    @FXML
    private ComboBox<Language> comboBox;

    public LanguageBox(MainCtrl mainCtrl, ConfigReader configReader) {
        this.mainCtrl = mainCtrl;
        this.configReader = configReader;

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/LanguageBox.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(LanguageBox.this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        initialize();
    }

    private void initialize(){
        // Add converter to convert Language to cell
        comboBox.setCellFactory(new Callback<ListView<Language>, ListCell<Language>>() {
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
        comboBox.setButtonCell(new IconTextCellClass());

        this.comboBox.setItems(FXCollections.observableArrayList(Language.values()));
        this.setValue(mainCtrl.getTranslator().getLanguage());

        // Listen for language changes
        mainCtrl.getTranslator().addLanguageChangeListener(this);
    }

    @FXML
    private void selectLanguage() {
        mainCtrl.getTranslator().setLanguage(comboBox.getValue(), configReader);
    }

    public void setValue(Language language) {
        this.comboBox.setValue(language);
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        setValue((Language) event.getNewValue());
    }
}