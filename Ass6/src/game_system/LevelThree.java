// 318522018 Amitai Bloch
package game_system;
import objects.Block;
import objects.Velocity;
import shapes.Point;
import sprites.Sprite;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
/**
 * class Levelthree.
 * holds the information for level three.
 */
public class LevelThree implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 3;
    }
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> list = new ArrayList<>();
        Velocity v1 = Velocity.fromAngleAndSpeed(290, 10);
        list.add(v1);
        Velocity v2 = Velocity.fromAngleAndSpeed(240, 10);
        list.add(v2);
        Velocity v3 = Velocity.fromAngleAndSpeed(280, 10);
        list.add(v3);
        return list;
    }

    @Override
    public int paddleSpeed() {
        return 10;
    }

    @Override
    public int paddleWidth() {
        return 300;
    }

    @Override
    public String levelName() {
        return "Power of Three";
    }

    @Override
    public Sprite getBackground() {
        return null;
    }

    @Override
    public List<Block> blocks() {
        List<Block> list = new ArrayList<>();
        Random rand = new Random(); // create a random-number generator
        for (int i = 0; i < 6; i++) {
            int r = rand.nextInt(255);
            int g = rand.nextInt(255);
            int b = rand.nextInt(255);
            Color color = new Color(r, g, b);
            for (int j = i; j < 12; j++) {
                Block block = new Block((new shapes.Rectangle(new Point(170 + j * 50, 120 + i * 20),
                        50, 20)), color);
                list.add(block);
            }
        }
        return list;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 57;
    }
}
