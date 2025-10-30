// 318522018 Amitai Bloch
package game_system;
import biuoop.DrawSurface;
import sprites.Sprite;

/**
 * class ScoreKeeper.
 * keeps the score.
 */
public class ScoreKeeper implements Sprite {
    private GameLevel g;

    /**
     * @param game Game
     * ScoreKeeper constructor.
     */
    public ScoreKeeper(GameLevel game) {
        this.g = game;
    }
    /**.
     * @param d DrawSurface
     *  draw the sprite to the screen
     */
    public void drawOn(DrawSurface d) {
        int i = this.g.getScore().getValue();
        String s = Integer.toString(i);
        d.drawText(390, 18, "Score: " + s, 18);
    }

    @Override
    public void timePassed() {

    }

    /**
     * .
     * adds the block to the game
     */
    public void addToGame() {
        this.g.addSprite(this);
    }
}
