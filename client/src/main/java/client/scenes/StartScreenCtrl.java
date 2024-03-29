package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import jakarta.inject.Inject;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class StartScreenCtrl implements Initializable {
    private final ServerUtils server;

    private final MainCtrl mainCtrl;

    @FXML
    private Button joinButton;

    @FXML
    private Button createButton;

    @FXML
    private TextField createTextBox;

    @FXML
    private TextField joinTextBox;

    @FXML
    private ListView<String> eventList;

    @FXML
    private Label allEventsLabel;

    @FXML
    private Label createNewLabel;

    @FXML
    private Label joinEventLabel;

    @FXML
    private Label recentlyViewedEventsLabel;

    private List<Event> recentlyViewed = new LinkedList<>();

    @Inject
    public StartScreenCtrl(ServerUtils server, MainCtrl mainCtrl){
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    public void createEvent(){
        try {
            String inputTitle = createTextBox.getText();
            if (inputTitle.isEmpty()){
                startScreenAlert("A Title is required!");
                return;
            }
            Event event = server.createEvent(inputTitle);
            recentlyViewed.addFirst(event);
            displayInViewList();
            mainCtrl.showEventOverview(event);
        } catch (Exception e){
            e.printStackTrace();
        }

    }

    public void joinEvent(){
        try {
            String inputCode = joinTextBox.getText();
            Event event = server.getEventByInviteCode(inputCode);
            // TODO make changing the invite code not lead to duplicate entries
            // since the invite code is different, the condition is false
            // so the "duplicate" event doesn't get deleted
            // but all events still point to the same one because the change
            // is persisted to the db
            if (recentlyViewed.contains(event)){
                recentlyViewed.remove(event);
            }
            recentlyViewed.addFirst(event);
            displayInViewList();
            mainCtrl.showEventOverview(event);
        } catch (Exception e){ //This needs to be changed to handle the 404 error
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        displayInViewList();
        eventList.getSelectionModel().
                selectedItemProperty().addListener(new ChangeListener<String>()
                {
                    @Override
                    public void changed(ObservableValue<? extends String> observable,
                                        String oldValue, String newValue) {
                        String targetTitle = eventList.getSelectionModel().getSelectedItem();
                        Event targetEvent = null;
                        for (Event event : recentlyViewed){
                            if (event.getTitle().equals(targetTitle)){
                                targetEvent = event;
                            }
                        }
                        if (targetEvent != null) {
                            recentlyViewed.remove(targetEvent);
                            recentlyViewed.addFirst(targetEvent);
                            mainCtrl.showEventOverview(targetEvent);
                        }
                    }
                });
    }

    public void displayInViewList() {
        List<String> titles = recentlyViewed.stream().map(event -> event.getTitle()).toList();
        eventList.getItems().clear();
        eventList.getItems().addAll(titles);
    }

    private void startScreenAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setChildrenLanguage(Locale locale) {
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

        createButton.setText(bundle.getString("start.screen.createButtonLabel"));
        createTextBox.setPromptText(bundle.getString("start.screen.createTextBoxPrompt"));
        joinButton.setText(bundle.getString("start.screen.joinButtonLabel"));
        joinTextBox.setPromptText(bundle.getString("start.screen.joinTextBoxPrompt"));
        recentlyViewedEventsLabel.setText(
                bundle.getString("start.screen.recentlyViewedEventsLabel"));
        allEventsLabel.setText(bundle.getString("start.screen.allEventsLabel"));
        createNewLabel.setText(bundle.getString("start.screen.createNewLabel"));
        joinEventLabel.setText(bundle.getString("start.screen.joinEventLabel"));
    }

    public void translateToDutch(){
        mainCtrl.translateAll(new Locale("nl", "NL"));
    }

    public void translateToEnglish(){
        mainCtrl.translateAll(Locale.ENGLISH);
    }

}
