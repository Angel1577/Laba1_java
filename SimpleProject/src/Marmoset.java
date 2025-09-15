public class Marmoset extends Monkey{

    @Override
    public boolean be_aggressive() {
        return super.be_aggressive();
    }
    public String reac_mar(){
        if(super.be_aggressive() == true)
            return "Мартышка начала шипеть!";
        else
            return "Мартышка съела банан.";
    }

}
