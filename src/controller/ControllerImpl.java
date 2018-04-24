package controller;

import game.Game;
import game.GameImpl;
import game.GameMode;
import game.GameState;
import view.GameWindow;
import view.View;

/**
 * This is the controller, it is a filter between the view and the gameLoop. It makes sure the view doesn't access directly
 * to the main thread of the game.
 */
public final class ControllerImpl implements Controller {

    private View view;
    private GameLoop gameLoop;
    private Game game;
    private final HighscoreManager highscore;

    /**
     * 
     */
    public ControllerImpl() {
        this.highscore = new HighscoreManager();
    }

    @Override
    public void setView(final View view) {
        this.view = view;
    }

    @Override
    public void startGame(final GameMode mode) throws IllegalStateException {
        if (this.view == null) {
            throw new IllegalStateException();
        }
        final KeyInput input;
        this.game = new GameImpl(mode);
        this.gameLoop = new GameLoop(this.game, this.view, this.highscore);
        input = new KeyInput(game, this);
        this.game.setInput(input);
        this.view.switchWindow(new GameWindow(mode, input), GameWindow.TITLE);
        this.gameLoop.start();
    }

    @Override
    public HighscoreManager getHighscoreManager() {
        return this.highscore;
    }

    @Override
    public void abortGameLoop() {
        if (this.gameLoop != null) {
            this.gameLoop.abort();
        }
    }

    @Override
    public void pauseGameLoop() {
        this.gameLoop.stop();
    }

    @Override
    public void resumeGameLoop() {
        this.gameLoop.resume();
    }

    @Override
    public GameState checkGameState() {
        return this.game.getState();
    } 

}
