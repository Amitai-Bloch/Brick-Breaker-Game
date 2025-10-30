// 318522018 Amitai Bloch
package game_system;
import objects.Block;
import objects.Velocity;
import shapes.Point;
import sprites.Sprite;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
/**
 * class LevelOne.
 * holds the information for level one.
 */
public class LevelOne implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 1;
    }
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> list = new ArrayList<>();
        Velocity v1 = Velocity.fromAngleAndSpeed(270, 7);
        list.add(v1);
        return list;
    }

    @Override
    public int paddleSpeed() {
        return 10;
    }

    @Override
    public int paddleWidth() {
        return 80;
    }

    @Override
    public String levelName() {
        return "Direct Hit";
    }

    @Override
    public Sprite getBackground() {
        return null;
    }

    @Override
    public List<Block> blocks() {
        List<Block> list = new ArrayList<>();
        Color color = Color.BLUE;
        Block block = new Block((new shapes.Rectangle(new Point(350, 120),
                100, 20)), color);
        list.add(block);
        return list;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 1;
    }
}
