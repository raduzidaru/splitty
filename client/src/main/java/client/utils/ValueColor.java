package client.utils;

import javafx.scene.paint.Color;

public enum ValueColor {
    NEGATIVE,
    NEUTRAL,
    POSITIVE;

    public Color getColor() {
        return switch (this) {
            case NEGATIVE -> Color.color(175 / 255.0, 43 / 255.0, 43 / 255.0);
            case NEUTRAL -> Color.color(0, 0, 0);
            case POSITIVE -> Color.color(87 / 255.0, 147 / 255.0, 59 / 255.0);
        };
    }
}
