package client.components;

import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.text.DecimalFormat;

public class ParticipantComponent extends AnchorPane implements Comparable<ParticipantComponent> {
    private static final Color POSITIVE_COLOR = Color.color(87 / 255.0, 147 / 255.0, 59 / 255.0);
    private static final Color NEUTRAL_COLOR = Color.color(0, 0, 0);
    private static final Color NEGATIVE_COLOR = Color.color(175 / 255.0, 43 / 255.0, 43 / 255.0);
    private static final DecimalFormat df = new DecimalFormat("0.00");

    @FXML
    private Label primaryLabel;
    @FXML
    private Label secondaryLabel;
    @FXML
    private Label valueLabel;
    @FXML
    private AnchorPane rectangle;
    @FXML
    private Button button;

    private String primaryText;
    private String secondaryText;
    private double value;

    public ParticipantComponent() {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/ParticipantComponent.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        rectangle.setOnMouseEntered(event -> {
            rectangle.pseudoClassStateChanged(PseudoClass.getPseudoClass("hover"), true);
        });
        rectangle.setOnMouseExited(event -> {
            rectangle.pseudoClassStateChanged(PseudoClass.getPseudoClass("hover"), false);
        });
        button.setOnAction((event) -> onClick());
    }

    public void onClick() {
        System.out.println("Clicked on " + getPrimaryText());
    }

    public String getPrimaryText() {
        return primaryText;
    }

    public String getSecondaryText() {
        return secondaryText;
    }

    public double getValue() {
        return value;
    }

    public ParticipantComponent setPrimaryText(String text) {
        primaryLabel.setText(text);
        primaryText = text;
        return this;
    }

    public ParticipantComponent setSecondaryText(String text) {
        secondaryLabel.setText(text);
        secondaryText = text;
        return this;
    }

    public ParticipantComponent setValue(double value) {
        StringBuilder out = new StringBuilder();
        if (value > 0) {
            out.append("+ ");
            this.valueLabel.setTextFill(POSITIVE_COLOR);
        } else if (value < 0) {
            out.append("- ");
            this.valueLabel.setTextFill(NEGATIVE_COLOR);
        } else {
            this.valueLabel.setTextFill(NEUTRAL_COLOR);
        }
        // Round to 2 decimals and strip minus sign
        out.append(df.format(Math.abs(value)));
        out.append(" EUR");
        valueLabel.setText(out.toString());
        this.value = value;
        return this;
    }

    @Override
    public int compareTo(ParticipantComponent o) {
        return Double.compare(value, o.getValue());
    }
}
