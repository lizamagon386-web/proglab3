public class PlaceLadderAction implements Action {
    private final Hill hill;

    public PlaceLadderAction(Hill hill) {
        this.hill = hill;
    }

    @Override
    public String getDescription() {
        return "Персонаж пытается установить лестницу на холм";
    }

    @Override
    public void execute(Person person) {

        if (person.placeLedder()) {
            hill.setHasLedder(true);
            System.out.println("Приставил лестницу");
        } else {
            throw new RuntimeException("Нет лестницы ");
        }
    }
}