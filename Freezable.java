package club_model;

public interface Freezable {
    final int  MAX_FREEZE_DAYS = 30 ;
    int daysLeft=30;

    public void  freeze(int days){
        
        if((this.daysLeft-days)=! 0){
            System.out.println("Mmebership Freezed");
           int this.daysLeft-=days;
        }
        else{
            throw FreezeLimitException{
                System.out.println("Freeze Limit Exceeded");
            }
        }
    }
     
       public int getFrozenDays{
              return (MAX_FREEZE_DAYS-this.daysLeft);
       }

}
