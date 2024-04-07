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

public class StartScreenCtrl implements Initializable {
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
    private Button showAllEventsButton;
    @FXML
    private Label addEventLabel;
    @FXML
    private Label createEventLabel;
    @FXML
    private TextField createEventInput;
    @FXML
    private Button createEventButton;
    @FXML
    private Label joinEventLabel;
    @FXML
    private TextField joinEventInput;
    @FXML
    private Button joinEventButton;
    @FXML
    private ImageView profilePicture;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;

    private final List<Event> recentlyViewed = new LinkedList<>();

    @Inject
    public StartScreenCtrl(ServerUtils server, MainCtrl mainCtrl,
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
        showAllEventsButton.textProperty().bind(
                translator.getBinding("startScreen.showAllEventsButton"));
        addEventLabel.textProperty().bind(
                translator.getBinding("startScreen.addEventLabel"));
        createEventLabel.textProperty().bind(
                translator.getBinding("startScreen.createEventLabel"));
        createEventInput.promptTextProperty().bind(
                translator.getBinding("startScreen.createEventInput"));
        createEventButton.textProperty().bind(
                translator.getBinding("startScreen.createEventButton"));
        joinEventLabel.textProperty().bind(
                translator.getBinding("startScreen.joinEventLabel"));
        joinEventInput.promptTextProperty().bind(
                translator.getBinding("startScreen.joinEventInput"));
        joinEventButton.textProperty().bind(
                translator.getBinding("startScreen.joinEventButton"));

        // Add circular image mask to icon
        Rectangle mask = new Rectangle(profilePicture.getFitWidth(), profilePicture.getFitHeight());
        mask.setArcHeight(100);
        mask.setArcWidth(100);
        mask.setEffect(new Reflection());
        profilePicture.setClip(mask);
    }

    public void createEvent(){
        try {
            String inputTitle = createEventInput.getText();
            if (inputTitle.isEmpty()){
                startScreenAlert("A Title is required!");
                return;
            }
            Event event = server.createEvent(inputTitle);
            recentlyViewed.addFirst(event);
            displayInViewList();
            mainCtrl.showEventOverview(event);
            createEventInput.setText("");
            server.send("/app/" + event.getId() + "/addUser",
                    server.getUserByName(configReader.getUsername()).getId());
        } catch (Exception e){
            e.printStackTrace();
        }

    }

    public void joinEvent(){
        try {
            String inputCode = joinEventInput.getText();
            Event event = server.getEventByInviteCode(inputCode);
            // TODO make changing the invite code not lead to duplicate entries
            // since the invite code is different, the condition is false
            // so the "duplicate" event doesn't get deleted
            // but all events still point to the same one because the change
            // is persisted to the db
            recentlyViewed.remove(event);
            recentlyViewed.addFirst(event);
            displayInViewList();
            mainCtrl.showEventOverview(event);
            joinEventInput.setText("");
            System.out.println(event.getId());
            System.out.println(server.getUserByName(configReader.getUsername()));
            if (!server.getUsers(event.getId())
                    .contains(server.getUserByName(configReader.getUsername()))) {
                server.send("/app/" + event.getId() + "/addUser",
                        server.getUserByName(configReader.getUsername()).getId());
            }
        } catch (Exception e){ //This needs to be changed to handle the 404 error
            e.printStackTrace();
        }
    }

    public void showAllEvents() {
        if (mainCtrl.getIsAdmin()){
            System.out.println("Show all events");
            mainCtrl.showAllEvents();
        } else {
            startScreenAlert("Only admins can view all events");
        }
    }

    public void displayInViewList() {
        List<EventComponent> components = new LinkedList<>();
        for (Event event : this.recentlyViewed) {
            components.add(new EventComponent(mainCtrl, server).setEvent(event));
        }
        container.getChildren().setAll(components);
    }

    private void startScreenAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void openProfile() {
        mainCtrl.createModal(new ProfileModal(mainCtrl, server, configReader));
    }
}
