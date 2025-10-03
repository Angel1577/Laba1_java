import java.util.Objects;

public class Monkey {
    boolean aggression;
    boolean strong_grip;
    int count;
    String name;


    public boolean be_aggressive(Banana banana){
        strong_grip =  Math.random() < 0.5;

        if(strong_grip && banana.GetRipe())
            aggression = true;
        else if (!strong_grip && !banana.GetRipe())
            aggression = true;
        else
            aggression = false;
        return aggression;
    }

    int GetCount (){
        return count;
    }


    public void reac(Banana banana){
        if(be_aggressive(banana))
            angry();
        else {
            eat();
            count++;
        }

    }

    public void eat() {
    }

    public void angry() {
    }

    public void info() {
    }
}
