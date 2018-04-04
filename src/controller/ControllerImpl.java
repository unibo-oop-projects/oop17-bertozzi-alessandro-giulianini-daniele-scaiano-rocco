package controller;

import game.Game;
import game.GameImpl;
import game.GameMode;
import game.GameState;
import view.GameWindow;
import view.View;

/**
 *
 */
public final class ControllerImpl implements Controller {

    private View view;
    private GameLoop gameLoop;
    private Game game;

    /**
     * 
     */
    public ControllerImpl() { }

    @Override
    public void setView(final View view) {
        this.view = view;
    }

    @Override
    public void startGame(final GameMode mode) {
        this.game = new GameImpl(mode);
        this.gameLoop = new GameLoop(this.game, this.view);
        this.view.switchWindow(new GameWindow(mode), GameWindow.TITLE);
        this.gameLoop.start();
    }

    @Override
    public void abortGameLoop() {
        if (this.gameLoop != null) {
            this.gameLoop.abort();
        }
    }

    @Override
    public void pauseGameLoop() {
//        this.gameLoop.stop();
    }

    @Override
    public void resumeGameLoop() {
//        this.gameLoop.notify();
    }

    @Override
    public GameState checkGameState() {
        return this.game.getState();
    } 

}
