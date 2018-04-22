package game;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import controller.KeyInput;
import game.SpecialEffect.SpecialEffectType;
import game.buffs.GlobalPowerUp;
import game.buffs.PlayerPowerUp;

/**
 * 
 */
public final class GameImpl implements Game {

    private static final int ASTEROID_DEAD = 10;
    private static final int ENEMY_DEAD = 100;
    private static final int POWER_UP_GOT = 150;

    private GameState state;
    private final GameMode mode;
    private final Player player1;
    private final Optional<Player> player2;
    private final Optional<List<Enemy>> enemies;
    private final Optional<List<Obstacle>> asteroids;
    private final List<Bullet> bullets;
    private final List<SpecialEffect> effects;
    private KeyInput input;
    private final InterfaceLevel level;
    private final Optional<List<Shoot>> shoots;
    private final List<PlayerPowerUp> playerPowerUps;
    private Optional<GlobalPowerUp> globalPowerUp;
    private int score;
    private boolean freeze;
    private boolean nuke;

    //line 41, 92, 99   //to testa obstacles
//    int timer=0;      to test obstacles

    /**
     * @param mode the gamemode chosen
     */
    public GameImpl(final GameMode mode) {
        this.effects = new ArrayList<>();
        this.mode = mode;
        this.state = GameState.RUNNING;
        this.bullets = new ArrayList<>();
        this.score = 0;
        this.freeze = false;
        this.player1 = new Player(ID.PLAYER, this);
        this.playerPowerUps = new ArrayList<>();
        this.globalPowerUp = Optional.empty();
        if (this.mode.equals(GameMode.MULTIPLAYER)) {
            this.player2 = Optional.of(new Player(ID.PLAYER2, this));
            this.enemies = Optional.empty();
            this.shoots = Optional.empty();
            this.level = null;
            this.asteroids = Optional.empty();
        } else {
            this.asteroids = Optional.of(new ArrayList<>());
            this.player2 = Optional.empty();
            this.shoots = Optional.of(new ArrayList<>());
            this.enemies = Optional.of(new ArrayList<>());
            this.level = new Level(this);
        }
    }

    /** This method needs to be synchronized or the gameLoop and the EDT can both access the lists at the same time. */
    @Override
    public synchronized void update() {
        if (!this.nuke) {
            this.input.update();
            this.playerPowerUps.forEach(pu -> pu.update());
            this.player1.update();
            if (this.mode.equals(GameMode.MULTIPLAYER)) {
                this.player2.get().update();
            }
            if (this.mode.equals(GameMode.SINGLEPLAYER) && !this.freeze) {
                this.enemies.get().forEach(e -> e.update());
                this.asteroids.get().forEach(a -> a.update());
                this.shoots.get().forEach(s -> s.update());
            }
            this.bullets.forEach(b -> b.update());
            this.effects.forEach(e -> e.update());
        }
        if (this.mode.equals(GameMode.SINGLEPLAYER) && this.globalPowerUp.isPresent()) {
            this.globalPowerUp.get().update();
        }
//        timer++;
    }
 
    /**
     * Passing from a level to another.
     */
    public void nextLevel() {
//        if (/*this.enemies.get().isEmpty()*/timer==1200) {
            if (this.enemies.get().isEmpty()) {
            this.clearEntitiesLeft();
            this.level.nextLevel();
//            timer=0;
        }
    }

    private void clearEntitiesLeft() {
        this.asteroids.get().forEach(a -> a.setDead());
        this.bullets.forEach(b -> b.setDead());
        this.shoots.get().forEach(s -> s.setDead());
        this.enemies.get().forEach(e -> e.setDead());
        this.effects.forEach(e -> e.setDead());
        this.playerPowerUps.stream().filter(pu -> pu.isActivated()).forEach(pu -> pu.reset());
        this.playerPowerUps.forEach(pu -> pu.setDead());
        if (this.globalPowerUp.isPresent() && this.globalPowerUp.get().isActivated()) {
            this.globalPowerUp.get().reset();
            this.globalPowerUp.get().setDead();
        }
        this.removeDeadEntities();
    }

    @Override
    public void checkCollisions() {
        if (this.mode.equals(GameMode.MULTIPLAYER)) {
            this.bullets.stream().filter(b -> b.getOwner() != this.player1.getID()).filter(b -> b.getHitbox().intersects(this.player1.getHitbox())).forEach(b -> {
                b.collide(this.player1);
                player1.collide(b);
            });
            this.bullets.stream().filter(b -> b.getOwner() != this.player2.get().getID()).filter(b -> b.getHitbox().intersects(this.player2.get().getHitbox())).forEach(b -> {
                b.collide(this.player2.get());
                player2.get().collide(b);
            });
            this.playerPowerUps.stream().filter(pu -> !pu.isActivated()).filter(pu -> pu.getHitbox().intersects(this.player2.get().getHitbox())).forEach(pu -> {
                pu.collide(this.player2.get());
                player2.get().collide(pu);
            });
        }
        if (this.mode.equals(GameMode.SINGLEPLAYER)) {
            this.enemies.get().stream().filter(e -> e.getHitbox().intersects(this.player1.getHitbox())).forEach(e -> {
                e.collide(this.player1);
                player1.collide(e);
            });
            this.asteroids.get().stream().filter(e -> e.getHitbox().intersects(this.player1.getHitbox())).forEach(e -> {
                e.collide(this.player1);
                player1.collide(e);
            });
            this.enemies.get().forEach(e -> this.bullets.stream()
                    .filter(b -> !b.isDead())
                    .filter(b -> b.getHitbox().intersects(e.getHitbox()))
                    .forEach(b -> {
                        b.collide(e);
                        e.collide(b);
                    }));
            this.shoots.get().stream().filter(s -> s.getHitbox().intersects(this.player1.getHitbox())).forEach(e -> {
                e.collide(this.player1);
                player1.collide(e);
            });
            if (this.globalPowerUp.isPresent() && !this.globalPowerUp.get().isActivated()) {
                if (this.globalPowerUp.get().getHitbox().intersects(this.player1.getHitbox())) {
                    this.globalPowerUp.get().setGame(this);
                    this.globalPowerUp.get().collide(this.player1);
                    this.score += (POWER_UP_GOT * 2);
                }
            }
        }
        this.playerPowerUps.stream().filter(pu -> !pu.isActivated()).filter(pu -> pu.getHitbox().intersects(this.player1.getHitbox())).forEach(pu -> {
            pu.collide(this.player1);
            this.score += POWER_UP_GOT;
        });
        if (this.mode.equals(GameMode.SINGLEPLAYER) && this.player1.isDead()) {
            this.state = GameState.LOST;
        } else if (this.mode.equals(GameMode.SINGLEPLAYER)) {
            this.nextLevel();
        } else if (this.mode.equals(GameMode.MULTIPLAYER) && (this.player1.isDead() || this.player2.get().isDead())) {
            this.state = GameState.ENDED;
        }
        this.removeDeadEntities();
    }

    private void removeDeadEntities() {
        if (this.mode.equals(GameMode.SINGLEPLAYER)) {
            final List<Enemy> deadEnemies = this.enemies.get().stream()
                    .filter(e -> e.isDead())
                    .peek(e -> this.score += ENEMY_DEAD * this.level.getLevel())
                    .peek(e -> this.effects.add(new SpecialEffect(ID.EFFECT, e.getPosition(), e.getHitbox(), SpecialEffectType.EXPLOSION)))
                    .collect(Collectors.toList());
            deadEnemies.forEach(e -> this.enemies.get().remove(e));
            final List<Obstacle> deadObstacles = this.asteroids.get().stream().filter(a -> a.isDead()).peek(a -> this.score += ASTEROID_DEAD).collect(Collectors.toList());
            deadObstacles.forEach(o -> this.asteroids.get().remove(o));
            this.shoots.get().removeIf(s -> s.isDead());
            if (this.globalPowerUp.isPresent() && this.globalPowerUp.get().isDead()) {
                this.globalPowerUp = Optional.empty();
            }
        }
        this.bullets.removeIf(b -> b.isDead());
        this.playerPowerUps.removeIf(pu -> pu.isDead());
        this.effects.removeIf(e -> e.isDead());
    }

    /** This method needs to be synchronized or the gameLoop and the EDT can both access the lists at the same time. */
    @Override
    public synchronized List<Entity> getEntities() {
        final List<Entity> temp = new LinkedList<>();
        temp.add(this.player1);
        if (this.player2.isPresent()) {
            temp.add(this.player2.get());
        }
        temp.addAll(this.bullets);
        if (this.enemies.isPresent()) {
            temp.addAll(this.enemies.get());
        }
        if (this.asteroids.isPresent()) {
            temp.addAll(this.asteroids.get());
        }
        if (this.shoots.isPresent()) {
            temp.addAll(this.shoots.get());
        }
        temp.addAll(this.playerPowerUps);
        temp.addAll(this.effects);
        if (this.globalPowerUp.isPresent()) {
            temp.add(globalPowerUp.get());
        }
        return temp;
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
    public int getLevel() {
        if (this.mode.equals(GameMode.SINGLEPLAYER)) {
            return level.getLevel();
        }
        return 0;
    }

    @Override
    public int getScore() {
        return this.score;
    }

    @Override
    public List<Player> getPlayer() {
        final List<Player> players = new ArrayList<>();
        players.add(this.player1);
        if (this.mode.equals(GameMode.MULTIPLAYER)) {
           players.add(this.player2.get());
        }
        return players;
    }

    @Override
    public List<Bullet> getBullets() {
        return this.bullets;
    }

    @Override
    public boolean player1Won() {
        return !this.player1.isDead();
    }

    /**
     * @return the list of enemies in the game
     */
    public Optional<List<Enemy>> getEnemies() {
        return this.enemies;
    }

    /**
     * @return the list of enemies's shoots in the game
     */
    public List<Shoot> getShoots() {
        if (this.mode.equals(GameMode.SINGLEPLAYER)) {
            return this.shoots.get();
        } else {
            return null;
        }
    }

    /**
     * @return the list of obstacles currently in game
     */
    public List<Obstacle> getObstacles() {
        return this.asteroids.get();
    }

    /**
     * @return the list of playerPowerUps
     */
    public List<PlayerPowerUp> getPlayerPowerUps() {
        return this.playerPowerUps;
    }

    /**
     * @param globalPowerUp the powerUp that has spawned
     */
    public void setGlobalPowerUp(final GlobalPowerUp globalPowerUp) {
        this.globalPowerUp = Optional.ofNullable(globalPowerUp);
    }

    /**
     * Sets or unsets freeze.
     */
    public void setFreeze() {
        this.freeze = !this.freeze;
    }

    /**
     * Sets or unsets nuke.
     */
    public void setNuke() {
        this.nuke = !this.nuke;
    }

    @Override
    public void setInput(final KeyInput input) {
        this.input = input;
    }
}
