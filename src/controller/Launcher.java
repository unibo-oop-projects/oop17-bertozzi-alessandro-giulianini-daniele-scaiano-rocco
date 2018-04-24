package controller;

import utilities.ImageLoader;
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
        ImageLoader.getLoader().findImages();
        final Controller controller = new ControllerImpl();
        final View view = new ViewImpl(controller);
        controller.setView(view);
        view.start();
    }
}
