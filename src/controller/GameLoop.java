package controller;

import game.Game;
import game.GameState;
import view.View;

/**
 *
 */
public final class GameLoop implements Runnable { 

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
        this.thread.start();
        this.state = GameLoopState.RUNNING;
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
        int fps = 60;
        long timePerFrame = 1000000000 / fps;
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
            try{
                Thread.sleep((lastTime - System.nanoTime() + timePerFrame) / 1000000);
            } catch (Exception e) {
                System.out.println("Fuck");
            }
            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                System.out.println("FPS:" + frames);
                frames = 0;
            }
        }
    }

    /**
     * Aborts the gameLoop.
     */
    public void abort() {
        this.stop();
        this.state = GameLoopState.ENDED;
    }
}
