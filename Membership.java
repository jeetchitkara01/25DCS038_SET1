package club_model;

public abstract class Membership {
    protected final int memberID;
    protected final String memberName;
    protected int noOfMonths;

    protected static int count;

    Membership(int memberID,String memberName,int noOfMonths){
        this.memberID =  memberID;
        this.memberName = memberName;
        
        if(noOfMonths>24 || noOfMonths<=0){
            throw InvalidDurationException{
                System.out.println("Enter months between 0 to 24");
            }
        
         else{
              this.noOfMonths = noOfMonths;
         }
        }
        

        count++;
    }

      Membership(String memberName){
        this(memberID,memberName,1);
        
    }

    public abstract String type();
    protected  abstract double monthlyFee();



   public double totalFee(){
       return this.monthlyFee()*this.noOfMonths;
    }

    public void receipt(){
        System.out.println(" ",memberID," ",memberName," ",this.type()," ",noOfMonths," ","Rs",this.totalFee());
    }

    public static int getCreated(){
                return count;
    }




}
