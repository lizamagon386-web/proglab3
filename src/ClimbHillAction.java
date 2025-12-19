public class ClimbHillAction implements Action {
    private final Hill hill;

    public ClimbHillAction(Hill hill) {
        this.hill = hill;
    }

    @Override
    public String getDescription() {
        return "Персонаж начинает забираться на холм";
    }

    @Override
    public void execute(Person person) {
        int ladderLength = 20;
        int hillHeight = hill.getHeight();

        System.out.println("Высота холма: " + hillHeight + ", Лестница: " + ladderLength);

        if (Math.random() < 0.5) {
            System.out.println("Пока лез по лестнице, решил глянуть в трубу");
            person.see();
            person.setSeen(true);
        }

        if (hillHeight <= ladderLength) {
            person.setOnTheHill(true);
            System.out.println("Персонаж забрался.");
        } else {
            System.out.println("Лестница слишком короткая");
        }
    }
}