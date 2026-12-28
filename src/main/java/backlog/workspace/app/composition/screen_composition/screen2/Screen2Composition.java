package backlog.workspace.app.composition.screen_composition.screen2;

import backlog.workspace.desktop.screen_GUI.screen_button.IScreenButton;
import backlog.workspace.desktop.screen_GUI.screen_button.ScreenButton1;
import backlog.workspace.desktop.screen_GUI.screen_textfield.ITextField;
import backlog.workspace.desktop.screen_GUI.screen_textfield.MessageInputField;
import backlog.workspace.desktop.screen_GUI.screen_title.IScreenTitle;
import backlog.workspace.desktop.screen_GUI.screen_title.ScreenTitle1;
import backlog.workspace.desktop.screen_manage.screen_status.IScreenStatus;
import backlog.workspace.desktop.screen_manage.screen_status.ScreenVBox1;

import java.util.function.Consumer;

public class Screen2Composition implements IScreen2Composition {

    private final IScreenTitle addMsgTitle;
    private final IScreenButton cancelBtn;
    private final IScreenButton confirmBtn;
    private final ITextField inputTxtField;

    private final IScreenStatus screen2;

    public Screen2Composition() {
        this.addMsgTitle = new ScreenTitle1("add your message");
        this.cancelBtn = new ScreenButton1("cancel");
        this.confirmBtn = new ScreenButton1("confirm");
        this.inputTxtField = new MessageInputField();

        this.screen2 = new ScreenVBox1(
                15,
                addMsgTitle.node(),
                cancelBtn.node(),
                confirmBtn.node(),
                inputTxtField.node()
        );
    }

    @Override
    public void setCancelBtnAction(Consumer<ITextField> action) {
        cancelBtn.setOnAction(_ -> action.accept(inputTxtField));
    }

    @Override
    public void setConfirmBtnAction(Consumer<ITextField> action) {
        confirmBtn.setOnAction(_ -> action.accept(inputTxtField));
    }

    @Override
    public IScreenStatus getScreen() {
        return screen2;
    }

}
