public class Gibbon extends Monkey{

    @Override
    public boolean be_aggressive() {
        return super.be_aggressive();
    }
    public String reac_gib(){
        if(super.be_aggressive() == true)
            return "Гиббон начал ухать!";
        else
            return "Гиббон съел банан.";
    }
}
