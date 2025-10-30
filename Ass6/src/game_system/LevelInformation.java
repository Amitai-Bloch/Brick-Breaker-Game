// 318522018 Amitai Bloch
package game_system;
import objects.Block;
import objects.Velocity;
import sprites.Sprite;
import java.util.List;
/**
 * interface LevelInformation.
 * interface with methods that a level should implement.
 */
public interface LevelInformation {
    /**
     * @return int
     * returns the number of balls.
     */
    int numberOfBalls();
    /**
     * @return ListVelocity
     * returns a list with The initial velocity of each ball.
     */
    List<Velocity> initialBallVelocities();
    /**
     * @return int
     * returns the paddles movement speed.
     */
    int paddleSpeed();
    /**
     * @return int
     * returns the paddles width.
     */
    int paddleWidth();
    /**
     * @return String
     * returns the name of the level.
     */
    String levelName();
    /**
     * @return Sprite
     * returns a sprite with the background of the level.
     */
    Sprite getBackground();
    /**
     * @return listBlock
     * returns The Blocks that make up this level.
     */
    List<Block> blocks();
    /**
     * @return int
     * returns The Number of blocks that should be removed
     * before the level is considered to be "cleared".
     */
    int numberOfBlocksToRemove();
}
