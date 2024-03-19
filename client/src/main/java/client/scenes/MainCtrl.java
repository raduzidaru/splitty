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

import commons.Event;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Pair;

public class MainCtrl {

    private Stage primaryStage;

    private QuoteOverviewCtrl overviewCtrl;
    private Scene overview;

    private AddQuoteCtrl addCtrl;
    private Scene add;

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

    @SuppressWarnings("checkstyle:ParameterNumber")
    public void initialize(
            Stage primaryStage,
            Pair<QuoteOverviewCtrl, Parent> overview,
            Pair<AddQuoteCtrl, Parent> add,
            Pair<EventOverviewCtrl, Parent> eventOverview,
            Pair<StartScreenCtrl, Parent> startScreen,
            Pair<OpenDebtsCtrl, Parent> openDebts,
            Pair<ExpenseOverviewCtrl, Parent> expenseOverview,
            Pair<ContactDetailsCtrl, Parent> contactDetails
    ) {

        this.primaryStage = primaryStage;
        this.overviewCtrl = overview.getKey();
        this.overview = new Scene(overview.getValue());

        this.addCtrl = add.getKey();
        this.add = new Scene(add.getValue());

        this.eventOverviewCtrl = eventOverview.getKey();
        this.eventOverview = new Scene(eventOverview.getValue());

        this.expenseOverviewCtrl = expenseOverview.getKey();
        this.expenseOverview = new Scene(expenseOverview.getValue());

        this.startScreenCtrl = startScreen.getKey();
        this.startScreen = new Scene(startScreen.getValue());

        this.contactDetailsCtrl = contactDetails.getKey();
        this.contactDetails = new Scene(contactDetails.getValue());

        this.openDebtsCtrl = openDebts.getKey();
        this.openDebts = new Scene(openDebts.getValue());

        showStartScreen();
        primaryStage.show();
    }

    public void showOverview() {
        primaryStage.setTitle("Quotes: Overview");
        primaryStage.setScene(overview);
        overviewCtrl.refresh();
    }

    public void showContactDetails(Event event) {
        primaryStage.setTitle("Contact: Details");
        contactDetailsCtrl.setEventData(event);
        primaryStage.setScene(contactDetails);
    }

    public void showAdd() {
        primaryStage.setTitle("Quotes: Adding Quote");
        primaryStage.setScene(add);
        add.setOnKeyPressed(e -> addCtrl.keyPressed(e));
    }
    //TODO: include Event event as parameter that will come
    // from the starter screen when we have it
    public void showEventOverview(Event event){
        primaryStage.setTitle("Event: Showing Event Details");
        eventOverviewCtrl.getData(event);
        primaryStage.setScene(eventOverview);
    }

    public void showOpenDebts() {
        primaryStage.setTitle("Event: Showing Open Debts");
        // TODO: Load data into scene
        primaryStage.setScene(openDebts);
    }

    public void showExpenseOverview(Event event){
        primaryStage.setTitle("Expense: Adding Expense");
        expenseOverviewCtrl.setEventData(event);
        primaryStage.setScene(expenseOverview);
    }

    public void showStartScreen(){
        primaryStage.setTitle("Start Screen: Overview");
        startScreenCtrl.displayInViewList();
        primaryStage.setScene(startScreen);
    }

}
