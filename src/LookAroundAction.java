public class LookAroundAction implements Action {
    @Override
    public String getDescription() { return "Персонаж осматриваетс на холме"; }

    @Override
    public void execute(Person person) {

        person.see();
        person.setSeen(true);
    }
}