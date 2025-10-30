// 318522018 Amitai Bloch
import game_system.GameFlow;
import game_system.LevelInformation;
import game_system.LevelOne;
import game_system.LevelTwo;
import game_system.LevelThree;
import game_system.LevelFour;
import java.util.ArrayList;
import java.util.List;
//Noa:555

/**
 * class Ass5Game.
 * the class that holds the main.
 */
public class Ass6Game {
    /**
     * @param args (String[])
     * main
     */
    public static void main(String[] args) {
        int size = args.length;
        List<LevelInformation> levels = new ArrayList<>();
        LevelOne l1 = new LevelOne();
        LevelTwo l2 = new LevelTwo();
        LevelThree l3 = new LevelThree();
        LevelFour l4 = new LevelFour();
        if (size == 0) {
            levels.add(l1);
            levels.add(l2);
            levels.add(l3);
            levels.add(l4);
            GameFlow gf = new GameFlow();
            gf.runLevels(levels);
        } else {
            for (int i = 0; i < size; i++) {
                if (args[i].compareTo("1") == 0) {
                    levels.add(l1);
                }
                if (args[i].compareTo("2") == 0) {
                    levels.add(l2);
                }
                if (args[i].compareTo("3") == 0) {
                    levels.add(l3);
                }
                if (args[i].compareTo("4") == 0) {
                    levels.add(l4);
                }
            }
            GameFlow gf = new GameFlow();
            gf.runLevels(levels);
        }
    }
}
