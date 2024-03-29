package client.components;

import client.scenes.MainCtrl;
import commons.BankDetails;
import commons.Event;
import commons.User;
import javafx.fxml.FXMLLoader;

import java.io.IOException;
import java.text.DecimalFormat;

public class ParticipantComponent extends BasicComponent
        implements Comparable<ParticipantComponent> {
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private BankDetails bankDetails;
    private Event event;
    private final MainCtrl mainCtrl;


    public ParticipantComponent(MainCtrl mainCtrl) {
        this.mainCtrl = mainCtrl;
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/ParticipantComponent.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        initialize();
    }

    public BankDetails getBankDetails() {
        return bankDetails;
    }

    public void setBankDetails(BankDetails bankDetails) {
        this.bankDetails = bankDetails;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public void onClick() {
        try {
            mainCtrl.showParticipantDetails(getUser(),event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public User getUser(){
        User u = new User(this.getPrimaryText(), this.getSecondaryText());
        u.setBankDetails(this.bankDetails);
        return u;
    }

    @Override
    public int compareTo(ParticipantComponent o) {
        return Double.compare(getValue(), o.getValue());
    }
}
