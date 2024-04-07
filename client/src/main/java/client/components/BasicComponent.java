package client.components;

import client.utils.ValueColor;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.Reflection;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

import java.io.IOException;
import java.text.DecimalFormat;

public class BasicComponent extends AnchorPane {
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
    @FXML
    private ImageView image;

    private String primaryText;
    private String secondaryText;
    private double value;

    public BasicComponent() {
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

    public void initialize() {
        rectangle.setOnMouseEntered(event -> {
            rectangle.pseudoClassStateChanged(PseudoClass.getPseudoClass("hover"), true);
        });
        rectangle.setOnMouseExited(event -> {
            rectangle.pseudoClassStateChanged(PseudoClass.getPseudoClass("hover"), false);
        });
        button.setOnAction((event) -> onClick());

        // Add circular image mask to icon
        Rectangle mask = new Rectangle(image.getFitWidth(), image.getFitHeight());
        mask.setArcHeight(100);
        mask.setArcWidth(100);
        mask.setEffect(new Reflection());
        image.setClip(mask);
    }

    public void onClick() {
        System.out.println("Clicked on " + getPrimaryText());
    }

    public void delete(){
        System.out.println("Deleted " + getPrimaryText());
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

    public BasicComponent setPrimaryText(String text) {
        primaryLabel.setText(text);
        primaryText = text;
        return this;
    }

    public BasicComponent setSecondaryText(String text) {
        secondaryLabel.setText(text);
        secondaryText = text;
        return this;
    }

    public BasicComponent setValue(double value) {
        StringBuilder out = new StringBuilder();
        if (value > 0) {
            out.append("+ ");
            this.valueLabel.setTextFill(ValueColor.POSITIVE.getColor());
        } else if (value < 0) {
            out.append("- ");
            this.valueLabel.setTextFill(ValueColor.NEGATIVE.getColor());
        } else {
            this.valueLabel.setTextFill(ValueColor.NEUTRAL.getColor());
        }
        // Round to 2 decimals and strip minus sign
        out.append(df.format(Math.abs(value)));
        out.append(" EUR");
        valueLabel.setText(out.toString());
        this.value = value;
        return this;
    }
}
