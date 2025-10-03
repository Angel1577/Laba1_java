public class Gener_banana {
    public void banana_machine(Monkey monkey, int count) {

        for (int i = 0; i < count; i++) {
            Banana bana = new Banana();
            monkey.reac(bana);
        }
        System.out.println(" ");
    }
    public void banana_machine(Monkey monkeys[], int count){
        for (int i = 0; i < monkeys.length; i++) {
            banana_machine(monkeys[i], count);
            monkeys[i].info();
        }

    }
}
