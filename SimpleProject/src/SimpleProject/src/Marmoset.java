public class Marmoset extends Monkey{


    @Override
    public void eat() {
        System.out.println("Мартышка съедает банан");
    }

    @Override
    public void angry() {
        System.out.println("Мартышка начала шипеть" );
    }

    @Override
    public void info() {
        System.out.println("Количество съеденных мартышкой бананов: " + GetCount());
    }
}
