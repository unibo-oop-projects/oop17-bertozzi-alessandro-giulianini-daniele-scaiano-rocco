package game.enemy;

import game.Entity;
import game.GameImpl;
import game.ID;
import utilities.Pair;
import view.ViewImpl;

/**
 * Class to create smart enemy {@linkSmartEnemy} extends the abstract class {@link AbstractEnemy} and implements the interface {@link InterfaceEnemy}.
 *
 */
public class SmartEnemy extends AbstractEnemy {

    private static final int VEL = 1;
    private static final ID MYID = ID.SMART_ENEMY;
    private static final int HIT = ViewImpl.SCREEN_HEIGHT / 12;
    private static final int TIMESHOT = 75;
    private final GameImpl game;
    private boolean done;
    private int shotgun = 0;
    private int life = 3;
    private DirEnemy dir;
    /**
     * Classic Constructor of {@link SmartEnemy}.
     * @param game {@link GameImpl}.
     */
    public SmartEnemy(final GameImpl game) {
        super(new Pair<Integer, Integer>(0, 0), VEL, VEL, MYID, HIT);
        this.game = game;
        this.done = false;
    }
    /**
     * Method of {@link InterfaccEnemy}.
     * @return {@link AbstractEnemy}.
     */
    @Override
    public AbstractEnemy createThisEnemy() {
        createEnemy();
        setHitbox();
        return this;
    }
    /**
     * @Override method of {@Ilink InterfaceEnemy}.
     */
    @Override
    public void followPlayer() {
        dir = null;
        int kingX = game.getPlayer().get(0).getPosition().getX().intValue();
        int kingY = game.getPlayer().get(0).getPosition().getY().intValue();
        if (this.getPosition().getX() == kingX) {
            if (kingY >= this.getPosition().getY()) {
                this.getPosition().setY(this.getPosition().getY() + VEL);
                dir = DirEnemy.UP;
            } else {
                this.getPosition().setY(this.getPosition().getY() - VEL);
                dir = DirEnemy.DOWN;
            }
        } else if (this.getPosition().getY() == kingY) {
            if (kingX > this.getPosition().getX()) {
                this.getPosition().setX(this.getPosition().getX() + VEL);
                dir = DirEnemy.RIGHT;
            } else {
                this.getPosition().setX(this.getPosition().getX() - VEL);
                dir = DirEnemy.LEFT;
            }
        } else {
            if (kingY > this.getPosition().getY()) {
                this.getPosition().setY(this.getPosition().getY() + VEL);
                if (kingX > this.getPosition().getX()) {
                    this.getPosition().setX(this.getPosition().getX() + VEL);
                    dir = DirEnemy.U_R;
                } else {
                    this.getPosition().setX(this.getPosition().getX() - VEL);
                    dir = DirEnemy.U_L;
                }
            } else {
                this.getPosition().setY(this.getPosition().getY() - VEL);
                if (kingX > this.getPosition().getX()) {
                    this.getPosition().setX(this.getPosition().getX() + VEL);
                    dir = DirEnemy.D_R;
                } else {
                    this.getPosition().setX(this.getPosition().getX() - VEL);
                    dir = DirEnemy.D_L;
                }
            }
        }
        setHitbox();
    }
    /**
     * @Override method of {@link Entity}.
     */
    @Override
    public void update() {
        shotgun++;
        if (!done) {
            deleteList();
            done = true;
        }
        followPlayer();
        if (checkShotgun(shotgun, TIMESHOT)) {
            createShot(dir, game);
            shotgun = 0;
        }
    }
    /**
     * @Override method of {@link Entity}.
     * @param entity {@link Entity}.
     */
    @Override
    public void collide(final Entity entity) {
        switch (entity.getID()) {
        case SMART_ENEMY: case BASIC_ENEMY: case BIG_ENEMY: case FAST_ENEMY: case SHOOT:
            break;
        default: 
            life--;
        }
        if (life == 0) {
            this.setDead();
        }
    }
    /**
     * @Override method of {@Ilink InterfaceEnemy}.
     */
    @Override
    public DirEnemy randomMovement() {
        return null;
    }
}
