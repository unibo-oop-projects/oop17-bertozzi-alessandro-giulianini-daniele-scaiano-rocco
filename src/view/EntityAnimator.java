package view;

import java.awt.Image;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import controller.GameLoop;
import game.Bullet;
import game.Entity;
import game.SpecialEffect;
import game.TimedEntity;
import game.buffs.PowerUp;
import game.buffs.PowerUpType;
import utilities.ImageLoader;
import utilities.Pair;

/**
 * The class used to animate images.
 */
public class EntityAnimator {
    /**
     * The "time" each image need to be shown for.
     */
    public static final int FRAMES_FOR_EACH_IMAGE = GameLoop.FPS / 20;
    private final Map<Entity, List<Image>> animations;
    private final Map<Entity, Integer> currentImage;
    private final Map<Entity, Integer> timeOfLastImage;
    private int tick;

    /**
     * Creates a new Animator.
     */
    public EntityAnimator() {
        this.tick = 0;
        this.animations = new HashMap<>();
        this.currentImage = new HashMap<>();
        this.timeOfLastImage = new HashMap<>();
    }

    /**
     * @param e the object that needs to be displayed
     * @return the image for this entity. If it has an animation it returns the first image of the animation, if the 
     * animation is already started it returns the next image in the sequence
     * 
     */
    public Image getImage(final Entity e) {
        if (tick > GameLoop.FPS * 10) {
            this.removeUnusedEntities();
            this.tick = 0;
        }
        switch (e.getID()) {
        case BULLET : 
            return ImageLoader.BULLETS_IMAGES.get(new Pair<>(e.getID(), ((Bullet) e).getOwner())).get(0);
        case EFFECT :
            addIfNotPresent(e);
            return getRightImage(e);
        case POWER_UP :
            if (!((PowerUp) e).isActivated()) {
                return ImageLoader.POWER_UP_IMAGES.get(new Pair<>(e.getID(), ((PowerUp) e).getType())).get(0);
            } else {
                if (((PowerUp) e).getType() != PowerUpType.HEALTH_RECOVERY && ((PowerUp) e).getType() != PowerUpType.NUKE && ((PowerUp) e).getType() != PowerUpType.SHIELD) {
                    addIfNotPresent(e);
                    return getRightImage(e);
                }
                return null;
            }
        default :
//            if (e.getID() != ID.PLAYER && e.getID() != ID.PLAYER2 && e.getID() != ID.ENEMY && e.getID() != ID.ENL_OBSTACLE && e.getID() != ID.BNC_OBSTACLE && e.getID() != ID.SHOOT) {
////                System.out.println("No image for " + e.getID());
//                return ImageLoader.SPECIAL_EFFECT_ANIMATIONS.get(new Pair<>(ID.EFFECT, SpecialEffectType.EXPLOSION)).get(0);
//            }
            return ImageLoader.ENTITY_IMAGES.get(e.getID()).get(0);
        }
    }

    private void removeUnusedEntities() {
        final List<Entity> unusedEntities = this.animations.keySet().stream().filter(e -> e.isDead()).collect(Collectors.toList());
        unusedEntities.forEach(e -> {
            this.animations.remove(e);
            this.currentImage.remove(e);
            this.timeOfLastImage.remove(e);
        });
    }

    private Image getRightImage(final Entity entity) {
        final TimedEntity tEntity = (TimedEntity) entity;
        final int oldTime = timeOfLastImage.get(tEntity);
        final int currentTime = tEntity.getTimeLeft();
        if (oldTime - currentTime > FRAMES_FOR_EACH_IMAGE) {
            timeOfLastImage.put(tEntity, oldTime - FRAMES_FOR_EACH_IMAGE);
            currentImage.put(tEntity, (currentImage.get(tEntity) + 1) % animations.get(tEntity).size());
        }
        return animations.get(tEntity).get(currentImage.get(tEntity));
    }

    private void addIfNotPresent(final Entity entity) {
        if (!this.animations.containsKey(entity)) {
            switch (entity.getID()) {
            case POWER_UP : 
                this.animations.put(entity, ImageLoader.POWER_UP_ANIMATIONS.get(new Pair<>(entity.getID(), ((PowerUp) entity).getType())));
                this.timeOfLastImage.put(entity, ((PowerUp) entity).getTimeLeft());
                break;
            case EFFECT :
                this.animations.put(entity, ImageLoader.SPECIAL_EFFECT_ANIMATIONS.get(new Pair<>(entity.getID(), ((SpecialEffect) entity).getType())));
                this.timeOfLastImage.put(entity, ((SpecialEffect) entity).getTimeLeft());
                break;
            default : System.out.println("Error in addIfNotPresent");
            }
            this.currentImage.put(entity, 0);
        }
    }
}
