// 318522018 Amitai Bloch
package game_system;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import biuoop.Sleeper;
import objects.Block;
import objects.Collidable;
import objects.Paddle;
import objects.Velocity;
import shapes.Ball;
import shapes.Point;
import shapes.Rectangle;
import sprites.Sprite;
import sprites.SpriteCollection;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * class Game.
 * creates a Game
 */
public class GameLevel implements Animation {
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private GUI gui;
    private biuoop.Sleeper sleeper;
    private Counter countBlocks;
    private Counter countBalls;
    private Counter score;
    private AnimationRunner runner;
    private boolean running;
    private biuoop.KeyboardSensor keyboard;
    private LevelInformation li;


    /**.
     * @param li LevelInformation
     * @param gui GUI
     * @param score Counter
     * @param keyboard biuoop.KeyboardSensor
     * @param runner AnimationRunner
     * constructor for a Game
     */
    public GameLevel(LevelInformation li, GUI gui, Counter score, biuoop.KeyboardSensor keyboard,
                     AnimationRunner runner) {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.countBlocks = new Counter(0);
        this.countBalls = new Counter(0);
        this.score = score;
        this.gui = gui;
        this.runner = runner;
        this.keyboard = keyboard;
        this.sleeper = new Sleeper();
        this.li = li;
    }

    /**
     * @param c (collidable)
     * adds collidable to cellection
     */
    public void addCollidable(Collidable c) {
        environment.addCollidable(c);
    }
    /**
     * @param s (Sprite)
     * adds sprite to cellection
     */
    public void addSprite(Sprite s) {
        sprites.addSprite(s);
    }

    /**
     * Initialize a new game: create the Blocks and Ball (and Paddle)
     *      and add them to the game.
     */
    public void initialize() {
        this.keyboard = gui.getKeyboardSensor();
        Paddle paddle = new Paddle(this.li.paddleWidth(), 10,
                new Point(400 - (this.li.paddleWidth() / 2), 560), this.keyboard, this.li.paddleSpeed());
        paddle.addToGame(this);
        Block left = new Block((new Rectangle(new Point(0, 50),
                30, 550)), Color.GRAY);
        left.addToGame(this);
        Block up = new Block((new Rectangle(new Point(0, 20),
                800, 30)), Color.GRAY);
        up.addToGame(this);
        Block right = new Block((new Rectangle(new Point(770, 50),
                30, 550)), Color.GRAY);
        right.addToGame(this);
        Block down = new Block((new Rectangle(new Point(0, 600),
                800, 30)), Color.GRAY);
        down.addToGame(this);
        BlockRemover removeBlock = new BlockRemover(this, countBlocks);
        ScoreTrackingListener trackScore = new ScoreTrackingListener(score);
        List<Block> list = new ArrayList<>();
        list = this.li.blocks();
        for (int i = 0; i < this.li.numberOfBlocksToRemove(); i++) {
            Block block = new Block(list.get(i));
            this.countBlocks.increase(1);
            block.addHitListener(removeBlock);
            block.addHitListener(trackScore);
            block.addToGame(this);
            }
        ScoreKeeper sk = new ScoreKeeper(this);
        sk.addToGame();
    }
    /**.
     * creates the balls on top of the paddle
     */
    public void createBallsOnTopOfPaddle() {
        List<Velocity> list = new ArrayList<>();
        list = this.li.initialBallVelocities();
        BallRemover removeBall = new BallRemover(this, countBalls);
        for (int i = 0; i < this.li.numberOfBalls(); i++) {
            Ball ball = new Ball(400, 500, 5, Color.RED, this.environment);
            ball.setVelocity(list.get(i));
            this.countBalls.increase(1);
            ball.addHitListener(removeBall);
            ball.addToGame(this);
        }
    }
    /**
     * Run the game -- start the animation loop.
     */
    public void run() {
        this.createBallsOnTopOfPaddle(); // or a similar method
        this.running = true;
        // use our runner to run the current animation -- which is one turn of
        // the game.
        this.runner.run(this);
    // ...
    }

    /**
     * @param c Collidable
     * removes a collidable from the game.
     */
    public void removeCollidable(Collidable c) {
        this.environment.getCol().remove(c);
        this.environment.getCol().trimToSize();
    }

    /**
     * @param s Sprite
     * removes a sprite from the game.
     */
    public void removeSprite(Sprite s) {
        this.sprites.getCol().remove(s);
        this.sprites.getCol().trimToSize();
    }
    /**
     * @return Counter
     * returns the players score.
     */
    public Counter getScore() {
        return this.score;
    }
    /**.
     * @return boolean
     * checks if running the animation should stop
     */
    public boolean shouldStop() {
        return !this.running;
    }
    /**.
     * @param d DrawSurface
     * does one frame of animation on a given surface
     */
    public void doOneFrame(DrawSurface d) {
        this.sprites.drawAllOn(d);
        String s = this.li.levelName();
        d.setColor(Color.BLACK);
        d.drawText(500, 18, "Level Name: " + s, 18);
        this.sprites.notifyAllTimePassed();
        if (this.keyboard.isPressed("p")) {
            this.runner.run(new KeyPressStoppableAnimation(this.keyboard, KeyboardSensor.SPACE_KEY,
                    new PauseScreen(this.keyboard)));
        }
        if (this.countBlocks.getValue() == 0) {
            this.score.increase(100);
            d.setColor(Color.BLACK);
            d.drawText(500, 18, "Level Name: " + s, 18);
            this.sleeper.sleepFor(1500);
            this.running = false;
        }
        if (this.countBalls.getValue() == 0) {
            this.sleeper.sleepFor(1500);
            int i = this.getScore().getValue();
            String str = Integer.toString(i);
            this.runner.run(new KeyPressStoppableAnimation(this.keyboard, KeyboardSensor.SPACE_KEY,
                    new LoseScreen(this.keyboard, str)));
            this.gui.close();
            this.running = false;
        }
    }
    /**
     * @return Counter
     * returns the number of blocks.
     */
    public Counter getCountBlocks() {
        return this.countBlocks;
    }
    /**
     * @return Counter
     * returns the number of balls.
     */
    public Counter getCountBalls() {
        return this.countBalls;
    }
}
