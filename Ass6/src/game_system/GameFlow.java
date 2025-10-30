// 318522018 Amitai Bloch
package game_system;
import java.util.List;
import biuoop.GUI;
import biuoop.KeyboardSensor;

/**
 * class GameFlow.
 * creates the flow between levels.
 */
public class GameFlow {
    private GUI gui;
    private Counter score;
    private biuoop.KeyboardSensor keyboard;
    private AnimationRunner runner;
    /**
     * creates the flow between levels.
     */
    public GameFlow() {
        this.score = new Counter(0);
        this.gui = new GUI("Arkanoid", 800, 600);
        this.keyboard = gui.getKeyboardSensor();
        this.runner = new AnimationRunner(gui);
    }
    /**
     * @param levels ListLevelInformation
     * creates the flow between levels.
     * prints out if player won
     */
    public void runLevels(List<LevelInformation> levels) {
        // ...
        for (LevelInformation levelInfo : levels) {

            GameLevel level = new GameLevel(levelInfo, gui, score, keyboard, runner);

            level.initialize();
            while (level.getCountBlocks().getValue() > 0) {
                level.run();
            }

            if (level.getCountBalls().getValue() == 0) {
                break;
            }
        }
        String str = Integer.toString(score.getValue());
        this.runner.run(new KeyPressStoppableAnimation(this.keyboard, KeyboardSensor.SPACE_KEY,
                new WinScreen(this.keyboard, str)));
        gui.close();
    }
}