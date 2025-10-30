// 318522018 Amitai Bloch
package objects;
/**
 * interface HitNotifier.
 * a listener.
 */
public interface HitNotifier {
    /**
     * @param hl HitListener
     * adds a HitListener
     */
    void addHitListener(HitListener hl);
    /**
     * @param hl HitListener
     * removes a HitListener
     */
    void removeHitListener(HitListener hl);
}