// 318522018 Amitai Bloch
package objects;
import biuoop.DrawSurface;
import game_system.GameLevel;
import shapes.Ball;
import shapes.Point;
import shapes.Rectangle;
import sprites.Sprite;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * class Block.
 * Block creates a rectangle with a color.
 */
public class Block implements Collidable, Sprite, HitNotifier {

    private Rectangle rect;
    private java.awt.Color color;
    private List<HitListener> hitListeners;

    /**
     * @param rect Rectangle.
     * @param c Color
     * Block constructor creates a block.
     */
    public Block(Rectangle rect, Color c) {
        this.rect = rect;
        this.color = c;
        this.hitListeners = new ArrayList<>();
    }
    /**
     * @param b Block.
     * Block constructor creates a block.
     */
    public Block(Block b) {
        this.rect = b.rect;
        this.color = b.color;
        this.hitListeners = new ArrayList<>();
    }
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    /**
     * @return Rectangle
     * Return the "collision shape" of the object.
     */
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    /**.
     * @return Velocity
     * @param collisionPoint Point
     * @param currentVelocity Velocity
     * @param hitter Ball
     *  Notify the object that we collided with it at collisionPoint with
     *  a given velocity.
     *  The return is the new velocity expected after the hit (based on
     *  the force the object inflicted on us).
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if ((this.rect.getUpLine().isOnTheLine(this.rect.getUpLine(), collisionPoint))
                || (this.rect.getDownLine().isOnTheLine(this.rect.getDownLine(), collisionPoint))) {
            currentVelocity.setDy(-currentVelocity.getDy());
            this.notifyHit(hitter);
            return currentVelocity;
        }
        currentVelocity.setDx(-currentVelocity.getDx());
        this.notifyHit(hitter);
        return currentVelocity;
    }

    /**
     * @return color
     * getX-- return the color value of this Block
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * @param d DrawSurface
     * draw the block on the given DrawSurface
     */
    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.fillRectangle((int) this.rect.getUpperLeft().getX(), (int) this.rect.getUpperLeft().getY(),
                (int) this.rect.getWidth(), (int) this.rect.getHeight());
        d.setColor(Color.BLACK);
        d.drawRectangle((int) this.rect.getUpperLeft().getX(), (int) this.rect.getUpperLeft().getY(),
                (int) this.rect.getWidth(), (int) this.rect.getHeight());
    }

    @Override
    public void timePassed() {

    }

    /**
     * @param g Game
     * adds the block to the game
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }

    /**
     * @param game Game
     * removes the block from the game
     */
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
        game.removeCollidable(this);
    }
    /**
     * @param hl HitListener
     * adds a HitListener
     */
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }
    /**
     * @param hl HitListener
     * removes a HitListener
     */
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }
}
