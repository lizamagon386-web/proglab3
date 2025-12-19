/**
 *
 */

import java.util.ArrayList;
import java.util.List;

public class Person extends Placeable implements Alive, Tickable {
    public List<Item> items = new ArrayList<>();

    public Person(int x, int y) {
        super(x, y);
        items.add(new Ledder());
    }

    public boolean hasTruba() {
        for (Item i : items) {
            if (i.type == ItemType.TRUBA) {
                return true;
            }

        }
        return false;
    }

    public boolean placeLedder() {
        for (Item i : items) {
            if (i.type == ItemType.LEDDER) {
                items.remove(i);
                return true;
            }

        }
        return false;
    }

    public void setOnTheHill(boolean onTheHill) {
        this.onTheHill = onTheHill;
    }

    public void setSeen(boolean seen) {
        this.seen = seen;
    }
    @Override
    public void tick() {
        if (!hasTruba()) {
            executeAction(new GoHomeAction());
            return;
        }

        Hill viewHill = World.island.getViewHill();
        if (getX() != viewHill.getX() || getY() != viewHill.getY()) {
            executeAction(new MoveToHillAction(viewHill));
            return;
        }

        if (!viewHill.isHasLedder()) {
            executeAction(new PlaceLadderAction(viewHill));
            return;
        }

        if (!onTheHill) {
            executeAction(new ClimbHillAction(viewHill));
            return;
        }

        if (!seen) {
            executeAction(new LookAroundAction());
        }
    }


    private void executeAction(Action action) {
        System.out.println(action.getDescription());
        action.execute(this);
    }

    public boolean seen = false;
    public boolean onTheHill = false;

    public boolean isOnTheHill(){
        return onTheHill;
    }

    public void see(){
        if (!hasTruba()){
            throw new RuntimeException("Нет трубы");
        }

        /*if (!isOnTheHill()){
            throw new RuntimeException(" Не на холме");
        }*/

        World.SeeResult res = World.seeForShips(this);
        if (!res.ok()){
            System.out.println("Не получилосчь осмотреться");
            return;
        }
        System.out.println("Оглядывается");
        for (Ship s : res.ships()){
            System.out.print("Увидел "+ s.type);
            System.out.print(" под флагом " + s.flag);
            if (s.placeOnAnchor()){
                System.out.print(" на якоре");
            }
            System.out.print(", он стоит " + s.getSide() + " от острова");
            System.out.print(" в " + s.distanceHouseShip(World.island.house) + " милях от дома");
            System.out.println(" и в " + s.distanceCoastShip(World.island) + " милях от берега");
        }

    }

}
