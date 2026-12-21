import java.util.*;
public class ChangeCoin {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
        System.out.println("Enter amount paid");
       int amount=sc.nextInt();
       System.out.println("Enter ticket fare");
       int  fare=sc.nextInt();
       int change=amount-fare;
       System.out.printf("Change required : Rs %d | ",change);
       int[] money={500,200,100,50,20,10,5,2,1};
       for(int i=0 ;i<money.length;i++){
            int count=change/money[i];
            if(count>0){
                   System.out.printf(" %d x %d |",money[i],count);
                
            }
            change=change%money[i];
       }
    }
}
