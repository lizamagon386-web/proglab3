public class GoHomeAction implements Action {
    @Override
    public String getDescription() {
        return "У персонажа нет трубы и он идет домой";
    }

    @Override
    public void execute(Person person) {

        House house = World.island.house;
        person.setX(house.getX());
        person.setY(house.getY());
        System.out.println("Пришел домой за подзорной трубой");
        person.items.add(house.getItem(ItemType.TRUBA));
    }
}