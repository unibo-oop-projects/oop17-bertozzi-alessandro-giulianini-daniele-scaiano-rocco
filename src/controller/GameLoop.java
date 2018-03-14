package controller;

import game.Game;
import view.View;

/**
 *
 */
public final class GameLoop implements Runnable { 

    private Thread thread;
    private GameLoopState state;
    private Game game;
    private View view;
    /**
     * @param game the model of the game
     * @param view the view {@link OfDouble} the game
     */
    public GameLoop(final Game game, final View view) {
        this.game = game;
        this.view = view;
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
        double amountOfTicks = 60.0;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;
        while (this.state.equals(GameLoopState.RUNNING)) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;
            while (delta >= 1) {
                this.game.update();
                delta--;
            }
            if (this.state.equals(GameLoopState.RUNNING)) {
                this.view.draw(this.game.getEntities(), this.game.getState());
            }
            frames++;
            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                System.out.println("FPS:" + frames);
                frames = 0;
            }
        }
        stop();
    }
}
