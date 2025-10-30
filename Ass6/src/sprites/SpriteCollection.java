// 318522018 Amitai Bloch
package sprites;
import biuoop.DrawSurface;
import java.util.ArrayList;

/**
 * class SpriteCollection.
 * holds a collection of all the sprites in an environment.
 */
public class SpriteCollection {

    private ArrayList<Sprite> col;

    /**.
     * constructor for a SpriteCollection
     */
    public SpriteCollection() {
        this.col = new ArrayList<Sprite>();
    }
    /**
     * @param s (Sprite)
     * add the given collidable to the environment.
     */
    public void addSprite(Sprite s) {
        col.add(s);
    }
    /**
     * @return col
     * returns cellection
     */
    public ArrayList<Sprite> getCol() {
        return col;
    }
    /**
     *  call timePassed() on all sprites.
     */
    public void notifyAllTimePassed() {
        ArrayList<Sprite> newS = new ArrayList<>(this.col);
        int size = 0;
        size = newS.size();
        for (int i = 0; i < size; i++) {
            newS.get(i).timePassed();
        }
    }

    /**
     * @param d DrawSurface
     *  call drawOn(d) on all sprites.
     */
    public void drawAllOn(DrawSurface d) {
        int size = 0;
        size = col.size();
        for (int i = 0; i < size; i++) {
            col.get(i).drawOn(d);
        }
    }
}
