// 318522018 Amitai Bloch
package game_system;
/**
 * class Counter.
 * a basic counter.
 */
public class Counter {
    private int c;
    /**
     * @param count int
     * Counter constructor.
     */
    public Counter(int count) {
        this.c = count;
    }
    /**
     * @param number int
     * add number to current count.
     */
    public void increase(int number) {
        this.c = this.c + number;
    }
    /**
     * @param number int
     * subtract number from current count.
     */
    public void decrease(int number) {
        this.c = this.c - number;
    }
    /**
     * @return int
     * get current count.
     */
    public int getValue() {
        return this.c;
    }

}