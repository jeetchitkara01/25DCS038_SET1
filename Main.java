package club_app;

import club_model.BasicMembership;
import club_model.PremiumMembership;

public class Main {
    Mmebership obj1 = new BasicMembership(001,Asha,3);
    obj1.type();
    obj1.totalFee();

    Mmebership obj2 = new BasicMembership(002,Ravi,1);
    obj2.type();
    obj2.totalFee();

    Mmebership obj3 = new PremiumMembership(003,Meera,6);
    obj3.type();
    obj3.totalFee();

    Mmebership obj4 = new PremiumMembership(004,Karan,12);
    obj4.type();
    obj4.totalFee();

    Mmebership obj5 = new BasicMembership(005,Tina,0);

    

    obj3.freeze(20);
    obj3.freeze(15);
    obj4.freeze(30);
    obj1.freeze(10);

    getCreated();

    double total = obj1.totalFee() + obj2.totalFee() + obj3.totalFee() + obj4.totalFee();


}
