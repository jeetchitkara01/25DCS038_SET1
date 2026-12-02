package club_model;

public class PremiumMembership extends Membership implements Freezable {
    @Override public String type(){
        return "PREMIUM";

    }

    @Override protected double monthlyFee(){
        return 2500;
    }

    @Override public double totalFee(){
             if(this.noOfMonths>+6){
                return (super.totalFee()-(0.10*super.totalFee()));
             }
    }

    
}
