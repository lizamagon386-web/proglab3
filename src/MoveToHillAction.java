public class MoveToHillAction implements Action {
    private final Hill hill;
    public MoveToHillAction(Hill hill) { this.hill = hill; }

    @Override
    public String getDescription() { return "Персонаж идет к холму"; }

    @Override
    public void execute(Person person) {
        person.setX(hill.getX());
        person.setY(hill.getY());
        System.out.println("Подошел к холму");
    }
}