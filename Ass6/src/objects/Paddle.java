// 318522018 Amitai Bloch
package objects;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import game_system.GameLevel;
import shapes.Ball;
import shapes.Point;
import shapes.Rectangle;
import sprites.Sprite;

import java.awt.Color;

/**
 * class Paddle.
 * creates a paddle
 */
public class Paddle implements Sprite, Collidable {
    private biuoop.KeyboardSensor keyboard;
    private Rectangle rect;
    private java.awt.Color color;
    private int speed;

    /**
     * @param width (double)
     * @param height (double)
     * @param upperLeft (Point)
     * @param k (keyboard)
     * @param speed (int)
     * constructor for a paddle
     */
    public Paddle(double width, double height, Point upperLeft, KeyboardSensor k, int speed) {
        this.rect = new Rectangle(upperLeft, width, height, Color.BLACK);
        this.keyboard = k;
        this.color = Color.BLACK;
        this.speed = speed;
    }

    /**.
     * moves the paddle left
     */
    public void moveLeft() {
        //checking if reached the frame edge
        if (this.rect.getUpperLeft().getX() - this.speed <= 30) {
            this.rect.getUpperLeft().setX(30);
            return;
        }
        this.rect.getUpperLeft().setX(this.rect.getUpperLeft().getX() - this.speed);
    }

    /**.
     * moves the paddle right
     */
    public void moveRight() {
        //checking if reached the frame edge
        if (this.rect.getUpperLeft().getX() + this.rect.getWidth() + this.speed >= 770) {
            this.rect.getUpperLeft().setX(770 - this.rect.getWidth());
            return;
        }
        this.rect.getUpperLeft().setX(this.rect.getUpperLeft().getX() + this.speed);
    }

    /**.
     * updates the paddle to move
     */
    public void timePassed() {
        if (keyboard.isPressed(keyboard.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(keyboard.RIGHT_KEY)) {
            moveRight();
        }
    }

    /**.
     * @param d (DrawSurface)
     * draws the paddle on the surface
     */
    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.fillRectangle((int) this.rect.getUpperLeft().getX(), (int) this.rect.getUpperLeft().getY(),
                (int) this.rect.getWidth(), (int) this.rect.getHeight());
    }

    /**.
     * @return Rectangle
     */
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    /**.
     * @param collisionPoint Point
     * @param currentVelocity Velocity
     * @param hitter Ball
     * @return Velocity
     * checks how the paddle has been hit and updates its velocity
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if (this.rect.getRightLine().isOnTheLine(this.rect.getRightLine(), collisionPoint)
                || this.rect.getLeftLine().isOnTheLine(this.rect.getLeftLine(), collisionPoint)) {
            currentVelocity.setDx(-currentVelocity.getDx());
            currentVelocity.setDy(-currentVelocity.getDy());
            return currentVelocity;
        }
        double speed = Math.sqrt(currentVelocity.getDy() * currentVelocity.getDy()
                + currentVelocity.getDx() * currentVelocity.getDx());
        int region = 0;
        if ((collisionPoint.getX() - this.rect.getUpperLeft().getX()) <= (this.rect.getWidth() / 5)) {
            region = 0;
        } else if (((collisionPoint.getX() - this.rect.getUpperLeft().getX()) > (this.rect.getWidth() / 5))
                && ((collisionPoint.getX() - this.rect.getUpperLeft().getX()) < (this.rect.getWidth() / 5) * 2)) {
            region = 1;
        } else if (((collisionPoint.getX() - this.rect.getUpperLeft().getX()) >= (this.rect.getWidth() / 5) * 2)
            && ((collisionPoint.getX() - this.rect.getUpperLeft().getX()) <= (this.rect.getWidth() / 5) * 3)) {
            region = 2;
        } else if (((collisionPoint.getX() - this.rect.getUpperLeft().getX()) > (this.rect.getWidth() / 5) * 3)
                && ((collisionPoint.getX() - this.rect.getUpperLeft().getX()) <= (this.rect.getWidth() / 5) * 4)) {
            region = 3;
        } else if (((collisionPoint.getX() - this.rect.getUpperLeft().getX()) > (this.rect.getWidth() / 5) * 4)
                && ((collisionPoint.getX() - this.rect.getUpperLeft().getX()) <= this.rect.getWidth())) {
            region = 4;
        }
            if (region == 2) {
                currentVelocity.setDy(-currentVelocity.getDy());
                return currentVelocity;
            }
            Velocity v = Velocity.fromAngleAndSpeed(210 + 30 * region, speed);
            currentVelocity.setDx(v.getDx());
            currentVelocity.setDy(v.getDy());
            return currentVelocity;
    }

    /**.
     * @param g Game
     * adds the paddle to the game
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}