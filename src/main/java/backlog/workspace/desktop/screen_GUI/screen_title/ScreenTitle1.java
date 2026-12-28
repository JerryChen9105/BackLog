package backlog.workspace.desktop.screen_GUI.screen_title;

import backlog.workspace.desktop.screen_GUI.INode;
import javafx.scene.Node;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class ScreenTitle1 implements IScreenTitle {

    private final Text title;

    public ScreenTitle1(String str) {
        title = new Text(str);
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
