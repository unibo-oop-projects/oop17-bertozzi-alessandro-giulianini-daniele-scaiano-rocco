package controller;

import javax.swing.JPanel;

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
    private KeyInput input;

    @Override
    public void setView(final View view) {
        this.view = view;
    }

    @Override
    public void startGame(final GameMode mode) {
        this.game = new GameImpl(mode);
        this.gameLoop = new GameLoop(this.game, this.view);
        this.input = new KeyInput(game, this);
        this.game.setInput(this.input);
        final JPanel window = new GameWindow(mode, this.input); 
        this.view.switchWindow(window, GameWindow.TITLE);
        window.requestFocusInWindow();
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
