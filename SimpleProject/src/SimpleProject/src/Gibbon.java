public class Gibbon extends Monkey{
    @Override
    public void eat() {
        System.out.println("Гиббон съедает банан");
    }

    @Override
    public void angry() {
        System.out.println("Гиббон начал ухать" );
    }

    @Override
    public void info() {
        System.out.println("Количество съеденных гиббонов бананов: " + GetCount());
    }
}
