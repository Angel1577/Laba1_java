public class Monkey {
    boolean aggression;
    boolean strong_grip;
    boolean ripe_banana;
    int count;

    public boolean be_aggressive(){
        strong_grip =  Math.random() < 0.5;
        ripe_banana =  Math.random() < 0.5;

        if((strong_grip && ripe_banana) == true)
            aggression = true;
        else if ((!strong_grip && !ripe_banana) == true)
            aggression = true;
        else {
            aggression = false;
            count++;
        }
        return aggression;
    }

}
