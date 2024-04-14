package client.components;

import client.scenes.MainCtrl;
import client.utils.ServerUtils;
import client.utils.Translator;
import com.fasterxml.jackson.databind.ObjectMapper;
import commons.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.DirectoryChooser;

import java.io.*;

public class EventComponent extends BasicComponent {
    private MainCtrl mainCtrl;
    private Event event;
    private final ServerUtils server;

    @FXML
    private Button deleteButton;

    @FXML
    private Button backupButton;

    @FXML
    private Label numParticipantsLabel;

    @FXML
    private Label participantsLabel;

    public EventComponent(MainCtrl mainCtrl, ServerUtils server) {
        this.server = server;
        this.mainCtrl = mainCtrl;

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/EventComponent.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        initialize();

        deleteButton.setOnAction((event) -> delete());
        backupButton.setOnAction((event) -> backup());
        if (!mainCtrl.getIsAdmin()){
            deleteButton.disarm();
            deleteButton.setVisible(false);
            deleteButton.toBack();
            deleteButton.setText("");

            backupButton.disarm();
            backupButton.setVisible(false);
            backupButton.toBack();
            backupButton.setText("");
        }
    }

    public Event getEvent() {
        return event;
    }

    public EventComponent setEvent(Event event) {
        this.event = event;

        setPrimaryText(event.getTitle());
        numParticipantsLabel.setText(String.valueOf(event.getUsers().size()));

        Translator translator = mainCtrl.getTranslator();
        participantsLabel.textProperty().bind(translator.getBinding("eventComponent.participants"));
        return this;
    }

    public void onClick() {
        try {
            mainCtrl.showEventOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(){
        System.out.println("you deleted this event haha");
        server.deleteEvent(event);
    }

    public void backup(){
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle(mainCtrl.getTranslator().translate("backup.directoryChooser.title"));

        File defaultDirectory = new File(System.getProperty("user.dir"));
        chooser.setInitialDirectory(defaultDirectory);
        File selectedDirectory = chooser.showDialog(
                mainCtrl.getPrimaryStage()); // where to save file

        String pathname = selectedDirectory.getPath() + "\\" + this.event.getTitle();
        File backup = new File(pathname);
        try { // try creating the file
            while (!backup.createNewFile()){
                // TODO make this better? lol
                pathname += "_the_sequel";
                backup = new File(pathname);
            }
        } catch (IOException e){
            System.out.println(e);
            System.out.println("Couldn't create a new file");
        }

        try { // try writing to the created file
            BufferedOutputStream bos = new BufferedOutputStream(
                    new FileOutputStream(backup));

            // you cannot add an event that exists
            // you either have to first delete the event, or restart the server
            // (thus removing it from the database)
            ObjectMapper mapper = new ObjectMapper();
            Long id = event.getId();

            Event copy = server.getEventById(id);
            copy.setId(null);
            for (User u: copy.getUsers()){
                u.setId(null);
            }

            for (Expense e: copy.getExpenses()){
                e.setId(null);
                e.getPayer().setId(null);
                for (Debt d: e.getDebts()){
                    d.setId(null);
                    d.getUser().setId(null);
                }
            }

            String json = mapper.writeValueAsString(copy);

            bos.write(json.getBytes());
            bos.flush();
            bos.close();
            System.out.println("JSON written to: " + pathname);
        } catch (IOException e){
            System.out.println(e);
        }
    }
}
