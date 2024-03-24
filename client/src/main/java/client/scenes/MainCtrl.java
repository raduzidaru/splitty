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
import commons.Event;
import commons.Expense;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class MainCtrl {

    private Stage primaryStage;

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

    public void initialize(Stage primaryStage, MyFXML fxml) {
        this.primaryStage = primaryStage;

        var eventOverview = fxml.load(EventOverviewCtrl.class,
                "client", "scenes", "EventOverview.fxml");
        this.eventOverviewCtrl = eventOverview.getKey();
        this.eventOverview = new Scene(eventOverview.getValue());

        var startScreen = fxml.load(StartScreenCtrl.class,
                "client", "scenes", "StartScreen.fxml");
        this.startScreenCtrl = startScreen.getKey();
        this.startScreen = new Scene(startScreen.getValue());

        var openDebts = fxml.load(OpenDebtsCtrl.class,
                "client", "scenes", "OpenDebts.fxml");
        this.openDebtsCtrl = openDebts.getKey();
        this.openDebts = new Scene(openDebts.getValue());

        var expenseOverview = fxml.load(ExpenseOverviewCtrl.class,
                "client", "scenes", "ExpenseOverview.fxml");
        this.expenseOverviewCtrl = expenseOverview.getKey();
        this.expenseOverview = new Scene(expenseOverview.getValue());

        var contactDetails = fxml.load(ContactDetailsCtrl.class,
                "client", "scenes", "ContactDetails.fxml");
        this.contactDetailsCtrl = contactDetails.getKey();
        this.contactDetails = new Scene(contactDetails.getValue());

        var invitation = fxml.load(InvitationCtrl.class,
                "client", "scenes", "Invitation.fxml");
        this.invitationCtrl = invitation.getKey();
        this.invitation = new Scene(invitation.getValue());

        keyboardNavigation();

        showStartScreen();
        primaryStage.show();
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
    }

    public void showContactDetails(Event event) {
        primaryStage.setTitle("Contact: Details");
        contactDetailsCtrl.setEventData(event);
        primaryStage.setScene(contactDetails);
    }

    //TODO: include Event event as parameter that will come
    // from the starter screen when we have it
    public void showEventOverview(Event event){
        primaryStage.setTitle("Event: Showing Event Details");
        eventOverviewCtrl.getData(event);
        eventOverviewCtrl.setup();
        primaryStage.setScene(eventOverview);
    }

    public void showOpenDebts() {
        primaryStage.setTitle("Event: Showing Open Debts");
        // TODO: Load data into scene
        primaryStage.setScene(openDebts);
    }

    public void showExpenseOverview(Event event){
        primaryStage.setTitle("Expense: Adding Expense");
        expenseOverviewCtrl.setEventData(event, null);
        primaryStage.setScene(expenseOverview);
    }

    public void showExpenseOverviewWithData(Event event, Expense expense){
        primaryStage.setTitle("Expense: Editing Expense");
        expenseOverviewCtrl.setEventData(event, expense);
        primaryStage.setScene(expenseOverview);
    }

    public void showStartScreen(){
        primaryStage.setTitle("Start Screen: Overview");
        startScreenCtrl.displayInViewList();
        primaryStage.setScene(startScreen);
    }

    public void showInvitationScreen(Event event){
        primaryStage.setTitle("Event: Invitation Screen");
        invitationCtrl.setEvent(event);
        primaryStage.setScene(invitation);
    }
}
