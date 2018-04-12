package game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/**
 *
 */
public final class GameImpl implements Game {

//    private static final int ASTEROID_DEAD = 10;
//    private static final int ENEMY_DEAD = 100;
//    private static final int POWER_UP_GOT = 150;

    private GameState state;
    private final GameMode mode;
    private final Player player1;
    private final Optional<Player> player2;
    private final Optional<List<Enemy>> enemies;
    //private final List<Obstacle> asteroids;
    private final List<Bullet> bullets;
    private final List<SpecialEffect> effects;
    //AGGIUNTA DA SCAIANO
    private InterfaceLevel level;
    private final List<Shoot> shoots;
    
    private int score;
    //private int level;
    /**
     * @param mode the gamemode chosen
     */
    public GameImpl(final GameMode mode) {
        this.effects = new ArrayList<>();
        this.mode = mode;
        this.state = GameState.RUNNING;
        //this.level = 0;
        this.score = 0;
    }

    @Override
    public void update() {
//        this.player1.update();
//        if (this.mode.equals(GameMode.MULTIPLAYER)) {
//            this.player2.get().update();
//        }
//        if (this.mode.equals(GameMode.SINGLEPLAYER)) {
//            this.enemies.get().forEach(e -> e.update(this.player1.getPosition()));
//        }
//        this.asteroids.forEach(a -> a.update());
//        this.bullets.forEach(b -> b.update(this.bullets));
        this.effects.forEach(e -> e.update());
    }
 
    /**
     * Passing from a level to another.
     */
    public void nextLevel() {
//        if(this.enemies.isEmpty()) {
//            this.level++;
//            this.clearEntitiesLeft();
//            //SPAWN NEW ENTITIES
//        }
    }

    private void clearEntitiesLeft() {
//        this.asteroids.clear();
//        this.bullets.clear();
//        this.explosions.clear();
    }

    @Override
    public List<GameObject> getEntities() {
        return new LinkedList<>(this.effects);
    }

    @Override
    public GameMode getMode() {
        return this.mode;
    }

    @Override
    public GameState getState() {
        return this.state;
    }

    @Override
    public void checkCollisions() {
        //CHECK FOR COLLISIONS 
//        if (this.mode.equals(GameMode.SINGLEPLAYER) && this.player1.isDead()) {
//            this.state = GameState.LOST;
//        } else if (this.mode.equals(GameMode.SINGLEPLAYER)) {
//            this.nextLevel();
//        }
//        else if (this.mode.equals(GameMode.MULTIPLAYER) && (this.player1.isDead() || this.player2.isDead())) {
//            this.state = GameState.ENDED;
//        }
        this.removeDeadEntities();
    }

    private void removeDeadEntities() {
//        if (this.mode.equals(GameMode.SINGLEPLAYER)) {
//            this.enemies.get().stream()
//            .filter(e -> e.isDead())
//            .peek(e -> this.score + ENEMY_DEAD * this.level)
//            .peek(e -> this.explosions.add(new SpecialEffect(ID.EXPLOSION, e.getPosition(), SpecialEffectType.Explosion.getLifetime())))
//            .forEach(this.enemies.remove(e));
//        }
//        this.asteroids.stream().filter(a -> a.isDead()).peek(a -> this.score + ASTEROID_DEAD).forEach(a -> this.asteroids.remove(a));
//        this.bullets.stream().filter(b -> b.isDead()).forEach(b -> this.bullets.remove(b));
//        this.effects.stream().filter(e -> e.isDead()).forEach(e -> this.effects.remove(e));
    }

    @Override
    public int getLevel() {
        //return this.level;
    	return level.getLevel();
    }

    @Override
    public int getScore() {
        return this.score;
    }
//    /**
//     * @return the player/s currently in game
//     */
    public List<Player> getPlayer() {
        final List<Player> players = new ArrayList<>();
        players.add(this.player1);
        if (this.mode.equals(GameMode.MULTIPLAYER)) {
           players.add(this.player2.get());
        }
        return players;
    }
    /**
     * @return the list of bullets in the game
     */
    public List<Bullet> getBullets() {
        return this.bullets;
    }
    @Override
    public boolean player1Won() {
//        return !this.player1.isDead();
        return true;
    }
    
    /**
     * @return the list of enemies in the game
     */
    public Optional<List<Enemy>> getEnemies(){
    	return this.enemies;
    }
    
    /**
     * @return the list of enemies's shoots in the game
     */
    public List<Shoot> getShoots(){
    	return this.shoots;
    }
    
    /*public List<Obstacle> getObstacles(){
    	return this.asteroids;
    }*/
     
}
