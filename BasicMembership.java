package club_model;

public class BasicMembership extends Membership {
    @Override public String type(){
        return "BASIC";

    }

    @Override protected double monthlyFee(){
        return 1000;
    }




}
