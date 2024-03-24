package client.scenes;

import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

public class PopupWindowCtrl {
    private MainCtrl mainCtrl;

    @FXML
    private AnchorPane body;

    @Inject
    public PopupWindowCtrl(MainCtrl mainCtrl) {
        this.mainCtrl = mainCtrl;
    }

    public void setBody(AnchorPane component) {
        body.getChildren().setAll(component);
    }

    public void close() {
        mainCtrl.closePopup();
    }

    @FXML
    private void handleMouseClicked() {
        if (!body.isHover()) {
            close();
        }
    }
}
