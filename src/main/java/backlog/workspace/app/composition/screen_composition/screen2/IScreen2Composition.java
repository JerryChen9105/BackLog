package backlog.workspace.app.composition.screen_composition.screen2;

import backlog.workspace.app.composition.screen_composition.IScreenComposition;
import backlog.workspace.desktop.screen_GUI.screen_textfield.ITextField;

import java.util.function.Consumer;

public interface IScreen2Composition extends IScreenComposition {
    void setCancelBtnAction(Consumer<ITextField> action);

    void setConfirmBtnAction(Consumer<ITextField> action);
}
