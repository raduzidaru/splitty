package client.scenes;

import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

public class ModalWindowCtrl {
    private MainCtrl mainCtrl;

    @FXML
    private AnchorPane body;

    @Inject
    public ModalWindowCtrl(MainCtrl mainCtrl) {
        this.mainCtrl = mainCtrl;
    }

    public void setBody(AnchorPane component) {
        body.getChildren().setAll(component);
    }

    public void close() {
        mainCtrl.closeModal();
    }

    @FXML
    private void handleMouseClicked() {
        if (!body.isHover()) {
            close();
        }
    }
}
