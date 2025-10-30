// 318522018 Amitai Bloch
package game_system;
import objects.Block;
import objects.HitListener;
import shapes.Ball;

/**
 * class ScoreTrackingListener.
 * the listener that updates the score.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    /**
     * @param scoreCounter Counter
     * Counter constructor.
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * @param beingHit Block
     * @param hitter Ball
     * increase the score
     */
    public void hitEvent(Block beingHit, Ball hitter) {
       this.currentScore.increase(5);
    }
}
