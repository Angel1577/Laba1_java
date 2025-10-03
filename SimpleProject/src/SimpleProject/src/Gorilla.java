public class Gorilla extends Monkey{

    @Override
    public void eat() {
        System.out.println("Горилла съедает банан");
    }

    @Override
    public void angry() {
        System.out.println("Горилла начала бить себя в грудь" );
    }

    @Override
    public void info() {
        System.out.println("Количество съеденных гориллой бананов: " + GetCount());
    }

 }
