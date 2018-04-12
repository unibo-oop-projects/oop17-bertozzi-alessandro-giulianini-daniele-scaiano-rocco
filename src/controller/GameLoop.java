package controller;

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
    private Thread thread;
    private GameLoopState state;
    private Game game;
    private View view;
    private int score;
    private int level;

    /**
     * @param game the model of the game
     * @param view the view of the game
     */
    public GameLoop(final Game game, final View view) {
        this.game = game;
        this.view = view;
        this.score = 0;
        this.level = 1;
        this.state = GameLoopState.READY;
    }
 
    /**
     * 
     */
    public synchronized void start() {
        this.thread = new Thread(this);
        if (this.state.equals(GameLoopState.READY)) {
            this.thread.start();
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
        double timePerFrame = 1000000000 / FPS;
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;
        while (!this.state.equals(GameLoopState.ENDED)) {
            while (this.state.equals(GameLoopState.PAUSED)) {
                try {
                    Thread.sleep((long) (timePerFrame / 1000000));
                } catch (Exception e) {
                    this.state = GameLoopState.ENDED;
                }
                lastTime = System.nanoTime();
            }
            long now = System.nanoTime();
            delta += (now - lastTime) / timePerFrame;
            lastTime = now;
            while (delta >= 1) {
                this.game.update();          //qui servirebbero più thread per questi due metodi
                this.game.checkCollisions();
                delta -= 1;
            }
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    GameLoop.this.view.draw(GameLoop.this.game.getEntities(), GameLoop.this.score, GameLoop.this.level);
                }
            });
            if (!this.game.getState().equals(GameState.RUNNING)) {
                this.state = GameLoopState.ENDED;
            }
            frames++;
            if (lastTime - System.nanoTime() + timePerFrame > 0) {
                try {
                    Thread.sleep((long) (lastTime - System.nanoTime() + timePerFrame) / 1000000);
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
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                GameLoop.this.view.switchWindow(new EndScreen(GameLoop.this.game.getMode(), GameLoop.this.game.player1Won(), GameLoop.this.game.getScore(), GameLoop.this.view), EndScreen.TITLE);
            }
        });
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
