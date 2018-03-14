package controller;

import game.Game;
import game.GameImpl;
import game.GameMode;
import game.GameState;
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
    public void startGameLoop(final GameMode mode) {
        this.game = new GameImpl(mode);
        this.gameLoop = new GameLoop(this.game, this.view);
        this.gameLoop.start();
    }

    @Override
    public void abortGameLoop() {
        this.gameLoop.stop();
    }

    @Override
    public void pauseGameLoop() {
        this.gameLoop.pause();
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
