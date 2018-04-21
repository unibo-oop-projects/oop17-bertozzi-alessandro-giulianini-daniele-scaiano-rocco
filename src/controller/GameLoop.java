package controller;

import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

import game.Game;
import game.GameState;
import view.EndScreen;
import view.View;

/**
 *
 */
public final class GameLoop implements Runnable { 

    /**
     * The FPS at which the game is supposed to run.
     */
    public static final int FPS = 60;
    private static final double NANOSECONDS_PER_FRAME = 1000000000 / FPS;
    private static final double MILLISECONDS_PER_FRAME = 1000000 / FPS;
    private static final int NANO_TO_MILLI = 1000000;
    private GameLoopState state;
    private final Game game;
    private final View view;
    private final HighscoreManager highscore;

    /**
     * @param game the model of the game
     * @param view the view of the game
     * @param highscore the highscoreManager
     */
    public GameLoop(final Game game, final View view, final HighscoreManager highscore) {
        this.game = game;
        this.view = view;
        this.highscore = highscore;
        this.state = GameLoopState.READY;
    }
 
    /**
     * 
     */
    public synchronized void start() {
        final Thread thread;
        thread = new Thread(this);
        if (this.state.equals(GameLoopState.READY)) {
            thread.start();
            this.state = GameLoopState.RUNNING;
        }
    }

    /**
     * 
     */
    public synchronized void stop() {
            this.state = GameLoopState.PAUSED;
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;
        while (!this.state.equals(GameLoopState.ENDED)) {
            while (this.state.equals(GameLoopState.PAUSED)) {
                try {
                    Thread.sleep((long) MILLISECONDS_PER_FRAME);
                } catch (Exception e) {
                    this.state = GameLoopState.ENDED;
                }
                lastTime = System.nanoTime();
            }
            final long now = System.nanoTime();
            delta += (now - lastTime) / NANOSECONDS_PER_FRAME;
            lastTime = now;
            while (delta >= 1) {
                this.game.update();
                this.game.checkCollisions();
                delta -= 1;
            }
            try {
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        GameLoop.this.view.draw(GameLoop.this.game.getEntities(), GameLoop.this.game.getScore(), GameLoop.this.game.getLevel());
                    }
                });
            } catch (InvocationTargetException | InterruptedException e1) {
                e1.printStackTrace();
            }
            if (!this.game.getState().equals(GameState.RUNNING)) {
                this.state = GameLoopState.ENDED;
            }
            frames++;
            if (lastTime - System.nanoTime() + NANOSECONDS_PER_FRAME > 0) {
                try {
                    Thread.sleep((long) (lastTime - System.nanoTime() + NANOSECONDS_PER_FRAME) / NANO_TO_MILLI);
                } catch (Exception e) {
                    this.state = GameLoopState.ENDED;
                }
            }
            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                System.out.println("FPS:" + frames);
                frames = 0;
            }
        }
        this.highscore.checkHighscores(game.getScore());
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    GameLoop.this.view.switchWindow(new EndScreen(GameLoop.this.game.getMode(), GameLoop.this.game.player1Won(), GameLoop.this.game.getScore(), GameLoop.this.view), EndScreen.TITLE);
                }
            });
        } catch (InvocationTargetException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Aborts the gameLoop.
     */
    public void abort() {
        this.state = GameLoopState.ENDED;
    }

    /**
     * Resumes the gameLoop.
     */
    public void resume() {
        this.state = GameLoopState.RUNNING;
    }
}
