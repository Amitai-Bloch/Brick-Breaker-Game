// 318522018 Amitai Bloch
package game_system;
import objects.Block;
import objects.HitListener;
import shapes.Ball;

/**
 * class BallRemover.
 * a BallRemover is in charge of removing balls from the game, as well as keeping count
 * of the number of balls that remain.
 */
public class BallRemover implements HitListener {
    private GameLevel game;
    private Counter remainingBalls;

    /**
     * @param game Game
     * @param removedBalls Counter
     * BallRemover constructor.
     */
    public BallRemover(GameLevel game, Counter removedBalls) {
        this.game = game;
        this.remainingBalls = removedBalls;
    }

    /**
     * @param meaningless Block
     * @param hitter Ball
     * Balls that hit the bottom are removed.
     */
    public void hitEvent(Block meaningless, Ball hitter) {
        hitter.removeHitListener(this);
        hitter.removeFromGame(this.game);
        this.remainingBalls.decrease(1);
    }
}
