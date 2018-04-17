package view;

import java.awt.Image;

import utilities.ImageLoader;

/**
 * Class used to get the right image for the background of a window.
 */
public class BackgroundAnimator {
    private final String title;
    /**
     * @param title the title of the window that needs an image.
     */
    public BackgroundAnimator(final String title) {
        this.title = title;
    }

    /**
     * @return the background image
     */
    public Image loadImage() {
        return ImageLoader.BACKGROUND_IMAGES.get(title).get(0);
    }
}
