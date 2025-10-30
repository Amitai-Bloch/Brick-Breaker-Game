// 318522018 Amitai Bloch
package sprites;
import biuoop.DrawSurface;
/**
 * interface Sprite.
 * sprite is an object that will be drawn in the game.
 */
public interface Sprite {

    /**.
     * @param d DrawSurface
     *  draw the sprite to the screen
     */
    void drawOn(DrawSurface d);

    /**.
     *  notify the sprite that time has passed
     */
    void timePassed();
}