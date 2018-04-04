package controller;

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
        try {
            thread.join();
            this.state = GameLoopState.PAUSED;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void run() {
        long lastTime = System.nanoTime();
        long timePerFrame = 1000000000 / FPS;
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;
        while (!this.state.equals(GameLoopState.ENDED)) {
            if (this.state.equals(GameLoopState.PAUSED)) {
                try {
                    wait();
                    this.state = GameLoopState.RUNNING;
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            long now = System.nanoTime();
            delta += (now - lastTime) / timePerFrame;
            lastTime = now;
            while (delta >= 1) {
                this.game.update();
                this.game.checkCollisions();
                delta--;
            }
            this.view.draw(this.game.getEntities(), this.score, this.level);
            if (!this.game.getState().equals(GameState.RUNNING)) {
                this.state = GameLoopState.ENDED;
            }
            frames++;
            try {
                Thread.sleep((lastTime - System.nanoTime() + timePerFrame) / 1000000);
            } catch (Exception e) {
                this.state = GameLoopState.ENDED;
            }
            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                System.out.println("FPS:" + frames);
                frames = 0;
            }
        }
//        this.view.switchWindow(new EndScreen(this.game.getMode(), this.game.player1Won(), this.game.getScore()), EndScreen.END_SCREEN);
    }

    /**
     * Aborts the gameLoop.
     */
    public void abort() {
        this.stop();
        this.state = GameLoopState.ENDED;
    }
}
