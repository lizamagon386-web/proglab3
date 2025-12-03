import java.util.ArrayList;
import java.util.List;

public class Me extends Placeable implements Alive, Tickable {
    List<Item> items = new ArrayList<>();

    public Me(int x, int y) {
        super(x, y);
        items.add(new Ledder());
    }

    private boolean hasTruba() {
        for (Item i : items) {
            if (i.type == ItemType.TRUBA) {
                return true;
            }

        }
        return false;
    }

    private boolean placeLedder() {
        for (Item i : items) {
            if (i.type == ItemType.LEDDER) {
                items.remove(i);
                return true;
            }

        }
        return false;
    }

    @Override
    public void tick() {
        if (!hasTruba()) {
            this.setX(World.island.house.getX());
            this.setY(World.island.house.getY());
            System.out.println("Пришел домой за подзорной трубой");
            items.add(World.island.house.getItem(ItemType.TRUBA));
            return;
        }
        if (getX() != World.island.getViewHill().getX() || getY() != World.island.getViewHill().getY()) {git config --global user.name "Liza"
            this.setX(World.island.getViewHill().getX());
            this.setY(World.island.getViewHill().getY());
            System.out.println("Подошел к холму");
            return;
        }
        if (!World.island.getViewHill().isHasLedder()) {
            if (placeLedder()) {
                World.island.getViewHill().setHasLedder(true);
                System.out.println("Приставил лестницу");

            } else {
                throw new RuntimeException("Не получилось поставить лестницу");

            }
            return;
        }
        if (!onTheHill){
            onTheHill=true;
            System.out.println("Поднлся на холм");
        }


    }

    private boolean onTheHill = false;

}
