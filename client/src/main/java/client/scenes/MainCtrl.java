/*
 * Copyright 2021 Delft University of Technology
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package client.scenes;

import client.MyFXML;
import client.utils.ConfigReader;
import client.utils.Language;
import client.utils.Translator;
import commons.Event;
import commons.Expense;
import commons.User;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

public class MainCtrl {
    private Stage primaryStage;
    private MyFXML loader;
    private Translator translator;
    private ConfigReader configReader;

    private User user;
    private boolean isAdmin;

    private ModalWindowCtrl popupWindowCtrl;
    private Scene popupWindow;
    private Parent activeModal;

    private LoginCtrl loginCtrl;
    private Scene loginScreen;

    private StartScreenCtrl startScreenCtrl;
    private Scene startScreen;

    private EventOverviewCtrl eventOverviewCtrl;
    private Scene eventOverview;

    private OpenDebtsCtrl openDebtsCtrl;
    private Scene openDebts;

    private ExpenseOverviewCtrl expenseOverviewCtrl;
    private Scene expenseOverview;

    private ContactDetailsCtrl contactDetailsCtrl;
    private Scene contactDetails;

    private InvitationCtrl invitationCtrl;
    private Scene invitation;

    private ExpenseDetailsCtrl expenseDetailsCtrl;
    private Scene expenseDetails;

    private ParticipantDetailsCtrl participantDetailsCtrl;
    private Scene participantDetails;

    private EventListCtrl eventListCtrl;
    private Scene eventList;

    public void initialize(Stage primaryStage, MyFXML fxml) {
        this.primaryStage = primaryStage;
        this.loader = fxml;

        this.translator = loader.getInjector().getInstance(Translator.class);
        this.configReader = loader.getInjector().getInstance(ConfigReader.class);

        if (configReader.getLanguage().equals("dutch")) {
            this.translator.setLanguage(Language.NL, configReader);
        } else if (configReader.getLanguage().equals("english")) {
            this.translator.setLanguage(Language.EN, configReader);
        } else {
            this.translator.setLanguage(Language.EN, configReader);
            configReader.setLanguage("English");
        }

        loadScenes();

        // Close popups by pressing ESC
        primaryStage.addEventFilter(KeyEvent.KEY_PRESSED, (KeyEvent event) -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                boolean closed = closeModal();
                // Only stop further event propagation when a popup was closed
                if (closed) event.consume();
            }
        });

        keyboardNavigation();

        showLoginScene();
        primaryStage.show();
    }

    private void loadScenes() {
        var popupWindow = loader.loadPair(ModalWindowCtrl.class,
                "client", "scenes", "ModalWindow.fxml");
        this.popupWindowCtrl = popupWindow.getKey();
        this.popupWindow = new Scene(popupWindow.getValue());

        var eventOverview = loader.loadPair(EventOverviewCtrl.class,
                "client", "scenes", "EventOverview.fxml");
        this.eventOverviewCtrl = eventOverview.getKey();
        this.eventOverview = new Scene(eventOverview.getValue());

        var loginCtrlParentPair = loader.loadPair(LoginCtrl.class,
                "client", "scenes", "Login.fxml");
        this.loginCtrl = loginCtrlParentPair.getKey();
        this.loginScreen = new Scene(loginCtrlParentPair.getValue());

        var startScreen = loader.loadPair(StartScreenCtrl.class,
                "client", "scenes", "StartScreen.fxml");
        this.startScreenCtrl = startScreen.getKey();
        this.startScreen = new Scene(startScreen.getValue());

        var openDebts = loader.loadPair(OpenDebtsCtrl.class,
                "client", "scenes", "OpenDebts.fxml");
        this.openDebtsCtrl = openDebts.getKey();
        this.openDebts = new Scene(openDebts.getValue());

        var expenseOverview = loader.loadPair(ExpenseOverviewCtrl.class,
                "client", "scenes", "ExpenseOverview.fxml");
        this.expenseOverviewCtrl = expenseOverview.getKey();
        this.expenseOverview = new Scene(expenseOverview.getValue());

        var contactDetails = loader.loadPair(ContactDetailsCtrl.class,
                "client", "scenes", "ContactDetails.fxml");
        this.contactDetailsCtrl = contactDetails.getKey();
        this.contactDetails = new Scene(contactDetails.getValue());

        var invitation = loader.loadPair(InvitationCtrl.class,
                "client", "scenes", "Invitation.fxml");
        this.invitationCtrl = invitation.getKey();
        this.invitation = new Scene(invitation.getValue());

        var expenseDetails = loader.loadPair(ExpenseDetailsCtrl.class,
                "client", "scenes", "ExpenseDetails.fxml");
        this.expenseDetailsCtrl = expenseDetails.getKey();
        this.expenseDetails = new Scene(expenseDetails.getValue());

        var participantDetails = loader.loadPair(ParticipantDetailsCtrl.class,
                "client", "scenes", "ParticipantDetails.fxml");
        this.participantDetailsCtrl = participantDetails.getKey();
        this.participantDetails = new Scene(participantDetails.getValue());

        var eventList = loader.loadPair(EventListCtrl.class,
                "client", "scenes", "EventList.fxml");
        this.eventListCtrl = eventList.getKey();
        this.eventList = new Scene(eventList.getValue());
    }

    // Can't always be DI'd
    public MyFXML getLoader() {
        return loader;
    }

    // Can't always be DI'd
    public Translator getTranslator() {
        return translator;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean getIsAdmin() {
        return isAdmin;
    }

    public void setIsAdmin(boolean admin) {
        isAdmin = admin;
    }

    public void createModal(AnchorPane component) {
        closeModal();

        popupWindowCtrl.setBody(component);
        activeModal = popupWindow.getRoot();

        AnchorPane root = (AnchorPane) primaryStage.getScene().getRoot();
        root.getChildren().add(activeModal);
    }

    public boolean closeModal() {
        if (activeModal == null) return false;
        AnchorPane root = (AnchorPane) primaryStage.getScene().getRoot();
        boolean result = root.getChildren().remove(activeModal);
        activeModal = null;
        return result;
    }

    public void setScene(Scene scene) {
        closeModal();
        primaryStage.setScene(scene);
    }

    public void setScene(Scene scene, String title) {
        setScene(scene);
        primaryStage.setTitle(title);
    }

    // TODO expand
    public void keyboardNavigation(){
        this.invitation.addEventFilter(KeyEvent.KEY_PRESSED, new EventHandler<KeyEvent>() {
            final KeyCombination shiftC = new KeyCodeCombination(KeyCode.C,
                    KeyCombination.SHIFT_DOWN);
            public void handle(KeyEvent ke) {
                // escape goes back
                if (ke.getCode() == KeyCode.ESCAPE) {
                    System.out.println("Key Pressed: " + ke.getCode());
                    invitationCtrl.back();
                    ke.consume(); // <-- stops passing the event to next node
                }

                // shift + c copies the invite code to clipboard
                if (shiftC.match(ke)) {
                    System.out.println("Key Pressed: " + shiftC);
                    invitationCtrl.copy();
                    ke.consume(); // <-- stops passing the event to next node
                }
            }
        });

        this.expenseOverview.addEventFilter(KeyEvent.KEY_PRESSED, new EventHandler<KeyEvent>() {
            public void handle(KeyEvent ke) {
                // escape goes back
                if (ke.getCode() == KeyCode.ESCAPE) {
                    System.out.println("Key Pressed: " + ke.getCode());
                    expenseOverviewCtrl.abortButtonClicked();
                    ke.consume(); // <-- stops passing the event to next node
                }
            }
        });

        this.eventOverview.addEventFilter(KeyEvent.KEY_PRESSED, new EventHandler<KeyEvent>() {
            public void handle(KeyEvent ke) {
                // escape goes back
                if (ke.getCode() == KeyCode.ESCAPE) {
                    System.out.println("Key Pressed: " + ke.getCode());
                    eventOverviewCtrl.back();
                    ke.consume(); // <-- stops passing the event to next node
                }
            }
        });

        this.contactDetails.addEventFilter(KeyEvent.KEY_PRESSED, new EventHandler<KeyEvent>() {
            public void handle(KeyEvent ke) {
                // escape goes back
                if (ke.getCode() == KeyCode.ESCAPE) {
                    System.out.println("Key Pressed: " + ke.getCode());
                    contactDetailsCtrl.abortView();
                    ke.consume(); // <-- stops passing the event to next node
                }
            }
        });

//        this.eventList.addEventFilter(KeyEvent.KEY_PRESSED, new EventHandler<KeyEvent>() {
//            public void handle(KeyEvent ke) {
//                // escape goes back
//                if (ke.getCode() == KeyCode.ESCAPE) {
//                    System.out.println("Key Pressed: " + ke.getCode());
//                    eventListCtrl.back();
//                    ke.consume(); // <-- stops passing the event to next node
//                }
//            }
//        });
    }

    public void showContactDetails(Event event) {
        contactDetailsCtrl.setEventData(event);
        setScene(contactDetails, "Contact: Details");
    }

    public void showEventOverview(Event event){
        eventOverviewCtrl.getData(event);
        eventOverviewCtrl.setup();
        setScene(eventOverview, "Event: Showing Event Details");
    }

    public void showOpenDebts() {
        // TODO: Load data into scene
        setScene(openDebts, "Event: Showing Open Debts");
    }

    public void showExpenseOverview(Event event){
        expenseOverviewCtrl.setEventData(event, null);
        setScene(expenseOverview, "Expense: Adding Expense");
    }

    public void showExpenseOverviewWithData(Event event, Expense expense){
        expenseOverviewCtrl.setEventData(event, expense);
        setScene(expenseOverview, "Expense: Editing Expense");
    }

    public void showExpenseDetails(Expense expense){
        expenseDetailsCtrl.setData(expense);
        setScene(expenseDetails, "Expense: Showing Details");
    }

    public void showStartScreen(){
        startScreenCtrl.displayInViewList();
        setScene(startScreen, "Start Screen: Overview");
    }

    public void showInvitationScreen(Event event){
        primaryStage.setTitle("Event: Invitation Screen");
        invitationCtrl.setEvent(event);
        primaryStage.setScene(invitation);
    }

    public void showParticipantDetails(User user, Event event){
        participantDetailsCtrl.loadContents(user, event);
        setScene(participantDetails, "Participant: Details");
    }

    public void showLoginScene(){
        setScene(loginScreen, "Login");
        loginCtrl.setConfig();
    }

    public void showAllEvents(){
        eventListCtrl.displayInViewList();
        setScene(eventList, "Event List");
    }
}
