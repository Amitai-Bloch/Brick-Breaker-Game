// 318522018 Amitai Bloch
package game_system;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * class KeyPressStoppableAnimation.
 * decorator for ending and pause screens.
 */
public class KeyPressStoppableAnimation implements Animation {
    private KeyboardSensor keyboard;
    private boolean stop;
    private Animation animation;
    private String key;
    private boolean isAlreadyPressed = true;
    /**
     * @param animation Animation
     * @param sensor KeyboardSensor
     * @param key String
     * constructor for KeyPressStoppableAnimation.
     */
    public KeyPressStoppableAnimation(KeyboardSensor sensor, String key, Animation animation) {
        this.keyboard = sensor;
        this.stop = false;
        this.animation = animation;
        this.key = key;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        this.animation.doOneFrame(d);
        if (this.keyboard.isPressed(key)) {
            if (isAlreadyPressed) {
                return;
            }
            this.stop = true;
        } else {
            isAlreadyPressed = false;
        }
    }

    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}
