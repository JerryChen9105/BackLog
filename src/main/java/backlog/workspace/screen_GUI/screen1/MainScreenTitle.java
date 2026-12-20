package backlog.workspace.screen_GUI.screen1;

import backlog.workspace.screen_GUI.GUI_interface.ITextView;
import javafx.scene.Node;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import backlog.workspace.screen_GUI.GUI_interface.INode;

public class MainScreenTitle implements INode, ITextView {

    private final Text title;

    public MainScreenTitle() {
        title = new Text("BackLog");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
    }

    @Override
    public Node node() {
        return title;
    }

    @Override
    public void setText(String str) {
        title.setText(str);
    }

}
