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
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class MainCtrl {
    private Stage primaryStage;
    private MyFXML loader;

    private PopupWindowCtrl popupWindowCtrl;
    private Scene popupWindow;
    private Parent activePopup;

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

    public void initialize(Stage primaryStage, MyFXML fxml) {
        this.primaryStage = primaryStage;
        this.loader = fxml;

        var popupWindow = fxml.loadPair(PopupWindowCtrl.class,
                "client", "scenes", "PopupWindow.fxml");
        this.popupWindowCtrl = popupWindow.getKey();
        this.popupWindow = new Scene(popupWindow.getValue());

        var eventOverview = fxml.loadPair(EventOverviewCtrl.class,
                "client", "scenes", "EventOverview.fxml");
        this.eventOverviewCtrl = eventOverview.getKey();
        this.eventOverview = new Scene(eventOverview.getValue());

        var startScreen = fxml.loadPair(StartScreenCtrl.class,
                "client", "scenes", "StartScreen.fxml");
        this.startScreenCtrl = startScreen.getKey();
        this.startScreen = new Scene(startScreen.getValue());

        var openDebts = fxml.loadPair(OpenDebtsCtrl.class,
                "client", "scenes", "OpenDebts.fxml");
        this.openDebtsCtrl = openDebts.getKey();
        this.openDebts = new Scene(openDebts.getValue());

        var expenseOverview = fxml.loadPair(ExpenseOverviewCtrl.class,
                "client", "scenes", "ExpenseOverview.fxml");
        this.expenseOverviewCtrl = expenseOverview.getKey();
        this.expenseOverview = new Scene(expenseOverview.getValue());

        var contactDetails = fxml.loadPair(ContactDetailsCtrl.class,
                "client", "scenes", "ContactDetails.fxml");
        this.contactDetailsCtrl = contactDetails.getKey();
        this.contactDetails = new Scene(contactDetails.getValue());

        // Close popups by pressing ESC
        primaryStage.addEventFilter(KeyEvent.KEY_PRESSED, (KeyEvent event) -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                boolean closed = closePopup();
                // Only stop further event propagation when a popup was closed
                if (closed) event.consume();
            }
        });

        showStartScreen();
        primaryStage.show();
    }

    public MyFXML getLoader() {
        return loader;
    }

    public void createPopup(AnchorPane component) {
        closePopup();

        popupWindowCtrl.setBody(component);
        activePopup = popupWindow.getRoot();

        AnchorPane root = (AnchorPane) primaryStage.getScene().getRoot();
        root.getChildren().add(activePopup);
    }

    public boolean closePopup() {
        if (activePopup == null) return false;
        AnchorPane root = (AnchorPane) primaryStage.getScene().getRoot();
        boolean result = root.getChildren().remove(activePopup);
        activePopup = null;
        return result;
    }

    public void setScene(Scene scene) {
        closePopup();
        primaryStage.setScene(scene);
    }

    public void setScene(Scene scene, String title) {
        setScene(scene);
        primaryStage.setTitle(title);
    }

    public void showContactDetails(Event event) {
        contactDetailsCtrl.setEventData(event);
        setScene(contactDetails, "Contact: Details");
    }

    //TODO: include Event event as parameter that will come
    // from the starter screen when we have it
    public void showEventOverview(Event event){
        eventOverviewCtrl.getData(event);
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

    public void showStartScreen(){
        startScreenCtrl.displayInViewList();
        setScene(startScreen, "Start Screen: Overview");
    }
}
