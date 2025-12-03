import java.util.List;

public class World implements Tickable, Runnable {
    static Island island = new Island("MyIsland", 100);
    List<Ship> ships = List.of(new Ship(120,180), new Ship(150,300));
    Me me = new Me(5, 5);

    @Override
    public void tick() {
        me.tick();
        for (Ship ship : ships) {
            ship.tick();
        }
    }

    @Override
    public void run() {
        while (true) tick();
    }
}
