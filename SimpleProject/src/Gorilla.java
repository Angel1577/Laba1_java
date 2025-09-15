public class Gorilla extends Monkey{

    @Override
    public boolean be_aggressive() {
        return super.be_aggressive();
    }
    public String reac_gor(){
        if(super.be_aggressive() == true)
            return "Горилла начала бить себя в грудь!";
        else
            return "Горилла съела банан.";
    }
 }
