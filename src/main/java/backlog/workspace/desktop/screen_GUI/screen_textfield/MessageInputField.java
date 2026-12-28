package backlog.workspace.desktop.screen_GUI.screen_textfield;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MessageInputField implements ITextField {

    private final TextField txtField;

    public MessageInputField() {
        txtField = new TextField();
        txtField.setPrefSize(450, 300);
        txtField.setAlignment(Pos.TOP_LEFT);
        txtField.setFont(Font.font("Arial", FontWeight.BLACK, 20));
    }

    @Override
    public void clear() {
        txtField.clear();
    }

    @Override
    public String getText() {
        return txtField.getText();
    }

    @Override
    public Node node() {
        return txtField;
    }

}
