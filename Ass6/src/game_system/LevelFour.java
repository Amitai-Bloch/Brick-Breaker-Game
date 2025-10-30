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
 * class LevelFour.
 * holds the information for level four.
 */
public class LevelFour implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 3;
    }
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> list = new ArrayList<>();
        Velocity v1 = Velocity.fromAngleAndSpeed(260, 10);
        list.add(v1);
        Velocity v2 = Velocity.fromAngleAndSpeed(270, 10);
        list.add(v2);
        Velocity v3 = Velocity.fromAngleAndSpeed(280, 10);
        list.add(v3);
        return list;
    }

    @Override
    public int paddleSpeed() {
        return 15;
    }

    @Override
    public int paddleWidth() {
        return 300;
    }

    @Override
    public String levelName() {
        return "Lucky in the sky";
    }

    @Override
    public Sprite getBackground() {
        return null;
    }

    @Override
    public List<Block> blocks() {
        List<Block> list = new ArrayList<>();
        Random rand = new Random(); // create a random-number generator
        for (int i = 0; i < 4; i++) {
            int r = rand.nextInt(255);
            int g = rand.nextInt(255);
            int b = rand.nextInt(255);
            Color color = new Color(r, g, b);
            for (int j = 1; j <= 20; j++) {
                Block block = new Block((new shapes.Rectangle(new Point(-7 + j * 37, 200 + i * 20),
                        37, 20)), color);
                list.add(block);
                if (j % 2 == 0) {
                    r = rand.nextInt(255);
                    g = rand.nextInt(255);
                    b = rand.nextInt(255);
                    color = new Color(r, g, b);
                }
            }
        }
        return list;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 80;
    }
}
