package backlog.workspace.desktop.screen_manage.screen_status;

import javafx.scene.Node;
import javafx.scene.layout.VBox;

public class ScreenVBox1 implements IScreenStatus {

    private final VBox root;

    public ScreenVBox1(double spacing, Node... nodes) {
        root = new VBox(spacing, nodes);
    }

    @Override
    public void show() {
        root.setVisible(true);
    }

    @Override
    public void hide() {
        root.setVisible(false);
    }

    @Override
    public Node getRoot() {
        return root;
    }

}
