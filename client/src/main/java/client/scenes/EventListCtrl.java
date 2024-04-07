package client.scenes;

import client.components.EventComponent;
import client.components.LanguageBox;
import client.components.ProfileModal;
import client.utils.ConfigReader;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.effect.Reflection;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

public class EventListCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final Translator translator;

    private final ConfigReader configReader;

    @FXML
    private Label headerLabel;
    @FXML
    private Label myEventsLabel;
    @FXML
    private VBox container;
    @FXML
    private Button backButton;
    @FXML
    private Button deleteButton;
    @FXML
    private ImageView profilePicture;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;

    @Inject
    public EventListCtrl(ServerUtils server, MainCtrl mainCtrl,
                           ConfigReader configReader, Translator translator) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.configReader = configReader;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        languageBox = new LanguageBox(mainCtrl, configReader);
        languageBoxMarker.getChildren().setAll(languageBox);

        displayInViewList();

        headerLabel.textProperty().bind(
                translator.getBinding("startScreen.headerLabel"));
        myEventsLabel.textProperty().bind(
                translator.getBinding("startScreen.myEventsLabel"));

        // Add circular image mask to icon
        Rectangle mask = new Rectangle(profilePicture.getFitWidth(), profilePicture.getFitHeight());
        mask.setArcHeight(100);
        mask.setArcWidth(100);
        mask.setEffect(new Reflection());
        profilePicture.setClip(mask);
    }

    public void displayInViewList() {
        List<EventComponent> components = new LinkedList<>();
        for (Event event : server.getEvents()) {
            components.add(new EventComponent(mainCtrl).setEvent(event));
        }

        container.getChildren().setAll(components);
    }

    private void eventsListAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void openProfile() {
        mainCtrl.createModal(new ProfileModal(mainCtrl, server, configReader));
    }

    public void back(){
        mainCtrl.showStartScreen();
    }

    public void delete(){
        System.out.println("You clicked on delete" + deleteButton.toString());
    }
}
