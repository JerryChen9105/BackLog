package backlog.workspace.desktop.screen_manage;

import backlog.workspace.desktop.screen_manage.screen_status.IScreenStatus;

import java.util.HashMap;
import java.util.Map;

public class ScreenManager {

    private final Map<ScreenType, IScreenStatus> statusTable;
    private final IScreenStatus[] statusContainer;

    public ScreenManager() {
        statusTable = new HashMap<>();

        statusContainer = new IScreenStatus[1];
        statusContainer[0] = null;
    }

    public ScreenManager register(ScreenType statusType, IScreenStatus status) {
        statusTable.put(statusType, status);
        status.hide();
        return this;
    }

    public void switchTo(ScreenType statusType) {
        var status = statusTable.get(statusType);
        if (status == null) return;

        if (statusContainer[0] != null) statusContainer[0].hide();
        status.show();
        statusContainer[0] = status;
    }

    public boolean hideCurrent() {
        if (statusContainer[0] == null) return false;
        statusContainer[0].hide();
        return true;
    }

    public boolean showCurrent() {
        if (statusContainer[0] == null) return false;
        statusContainer[0].show();
        return true;
    }

    public IScreenStatus checkCurrent() {
        return statusContainer[0];
    }

}
