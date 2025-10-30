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
 * class LevelTwo.
 * holds the information for level two.
 */
public class LevelTwo implements LevelInformation {

    @Override
    public int numberOfBalls() {
        return 10;
    }
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> list = new ArrayList<>();
        Velocity v1 = Velocity.fromAngleAndSpeed(260, 10);
        list.add(v1);
        Velocity v2 = Velocity.fromAngleAndSpeed(250, 10);
        list.add(v2);
        Velocity v3 = Velocity.fromAngleAndSpeed(240, 10);
        list.add(v3);
        Velocity v4 = Velocity.fromAngleAndSpeed(230, 10);
        list.add(v4);
        Velocity v5 = Velocity.fromAngleAndSpeed(220, 10);
        list.add(v5);
        Velocity v6 = Velocity.fromAngleAndSpeed(280, 10);
        list.add(v6);
        Velocity v7 = Velocity.fromAngleAndSpeed(290, 10);
        list.add(v7);
        Velocity v8 = Velocity.fromAngleAndSpeed(300, 10);
        list.add(v8);
        Velocity v9 = Velocity.fromAngleAndSpeed(310, 10);
        list.add(v9);
        Velocity v10 = Velocity.fromAngleAndSpeed(320, 10);
        list.add(v10);
        return list;
    }

    @Override
    public int paddleSpeed() {
        return 10;
    }

    @Override
    public int paddleWidth() {
        return 700;
    }

    @Override
    public String levelName() {
        return "Too Easy";
    }

    @Override
    public Sprite getBackground() {
        return null;
    }

    @Override
    public List<Block> blocks() {
        List<Block> list = new ArrayList<>();
        Random rand = new Random(); // create a random-number generator
        int r = rand.nextInt(255);
        int g = rand.nextInt(255);
        int b = rand.nextInt(255);
        Color color = new Color(r, g, b);
        for (int j = 1; j <= 20; j++) {
            Block block = new Block((new shapes.Rectangle(new Point(-7 + j * 37, 200),
                    37, 20)), color);
            list.add(block);
            if (j % 2 == 0) {
                r = rand.nextInt(255);
                g = rand.nextInt(255);
                b = rand.nextInt(255);
                color = new Color(r, g, b);
            }
        }
        return list;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 20;
    }
}
