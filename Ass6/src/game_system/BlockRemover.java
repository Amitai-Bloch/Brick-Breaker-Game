// 318522018 Amitai Bloch
package game_system;
import objects.Block;
import objects.HitListener;
import shapes.Ball;

/**
 * class BlockRemover.
 * a BlockRemover is in charge of removing blocks from the game, as well as keeping count
 * of the number of blocks that remain.
 */
public class BlockRemover implements HitListener {
    private GameLevel game;
    private Counter remainingBlocks;

    /**
     * @param game Game
     * @param removedBlocks Counter
     * BlockRemover constructor.
     */
    public BlockRemover(GameLevel game, Counter removedBlocks) {
        this.game = game;
        this.remainingBlocks = removedBlocks;
    }

    /**
     * @param beingHit Block
     * @param hitter Ball
     * Blocks that are hit should be removed
     * from the game.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeHitListener(this);
        beingHit.removeFromGame(this.game);
        this.remainingBlocks.decrease(1);
    }
}
