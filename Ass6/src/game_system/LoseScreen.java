// 318522018 Amitai Bloch
package game_system;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
/**
 * class LoseScreen.
 * Creates an animation of the screen you see when you lost.
 */
public class LoseScreen implements Animation {
    private KeyboardSensor keyboard;
    private boolean stop;
    private String score;
    /**
     * @param k KeyboardSensor
     * @param s String
     * Constructor for LoseScreen.
     */
    public LoseScreen(KeyboardSensor k, String s) {
        this.keyboard = k;
        this.stop = false;
        this.score = s;
    }
    /**.
     * @param d DrawSurface
     * does one frame of animation on a given surface
     */
    public void doOneFrame(DrawSurface d) {
        d.drawText(10, d.getHeight() / 2, "Game Over! Your score is " + score, 32);
    }
    /**.
     * @return boolean
     * checks if running the animation should stop
     */
    public boolean shouldStop() {
        return this.stop; }
}
