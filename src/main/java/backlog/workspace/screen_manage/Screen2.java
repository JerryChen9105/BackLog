package backlog.workspace.screen_manage;

import javafx.scene.Node;
import javafx.scene.layout.VBox;

public class Screen2 implements IScreenStatus {

    private final VBox root;
    private Runnable refreshAction = () -> {};

    public Screen2(double spacing, Node... nodes) {
        root = new VBox(spacing, nodes);
    }

    public void setRefreshAction(Runnable refreshAction) {
        this.refreshAction = refreshAction;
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
    public void refresh() {
        refreshAction.run();
    }

    @Override
    public Node getRoot() {
        return root;
    }

}
