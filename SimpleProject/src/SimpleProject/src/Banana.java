public class Banana {
    public boolean ripe;
    public Banana(){
        ripe = Math.random() < 0.5;
    }
    public boolean GetRipe(){
        return ripe;
    }
}
