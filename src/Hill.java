/**
 *
 */
public class Hill extends Placeable implements NotAlive {
    private final int height;

    public Hill(int x, int y, int height) {
        super(x, y);
        this.height = height;
    }

    private boolean hasLedder = false;

    @Override
    public void setX(int x) {
        throw new RuntimeException("Cannot move hill");
    }

    @Override
    public void setY(int y) {
        throw new RuntimeException("Cannot move hill");
    }

    public int getHeight() {
        return height;
    }

    public boolean isHasLedder() {
        return hasLedder;
    }

    public void setHasLedder(boolean hasLedder) {
        this.hasLedder = hasLedder;
    }
}
