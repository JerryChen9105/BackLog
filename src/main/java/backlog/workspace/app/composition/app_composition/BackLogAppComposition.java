package backlog.workspace.app.composition.app_composition;

public class BackLogAppComposition extends ApplicationComposition {

    @Override
    public IApplication createApplication() {
        return new BackLogApp();
    }

}
