// 318522018 Amitai Bloch
package game_system;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
/**
 * class PauseScreen.
 * Creates an animation of the screen you see when you pause the game.
 */
public class PauseScreen implements Animation {
    private KeyboardSensor keyboard;
    private boolean stop;
    /**
     * @param k KeyboardSensor
     * Constructor for PauseScreen.
     */
    public PauseScreen(KeyboardSensor k) {
        this.keyboard = k;
        this.stop = false;
    }
    /**.
     * @param d DrawSurface
     * does one frame of animation on a given surface
     */
    public void doOneFrame(DrawSurface d) {
        d.drawText(10, d.getHeight() / 2, "paused -- press space to continue", 32);
    }
    /**.
     * @return boolean
     * checks if running the animation should stop
     */
    public boolean shouldStop() {
        return this.stop;
    }
}
