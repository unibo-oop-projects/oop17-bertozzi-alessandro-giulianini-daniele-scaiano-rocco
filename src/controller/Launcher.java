package controller;

import view.View;
import view.ViewImpl;

/**
 * Where everything starts.
 */
public final class Launcher {
    /**
     * 
     */
    private Launcher() { }
    /**
     * @param args 
     */
    public static void main(final String[] args) {
        Controller controller = new ControllerImpl();
        View view = new ViewImpl(controller);
        controller.setView(view);
        view.start();
    }
}
