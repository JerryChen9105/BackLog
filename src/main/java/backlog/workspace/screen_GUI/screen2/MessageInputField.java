package backlog.workspace.screen_GUI.screen2;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import backlog.workspace.screen_GUI.GUI_interface.INode;
import backlog.workspace.screen_GUI.GUI_interface.ITextField;

public class MessageInputField implements INode, ITextField {

    private final TextField txtField;

    public MessageInputField() {
        txtField = new TextField();
        txtField.setPrefSize(450, 300);
        txtField.setAlignment(Pos.CENTER);
    }

    @Override
    public void clearTextField() {
        txtField.clear();
    }

    @Override
    public String extractMessage() {
        return txtField.getText();
    }

    @Override
    public Node node() {
        return txtField;
    }

}
