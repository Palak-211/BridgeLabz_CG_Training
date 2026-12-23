import java.util.*;
public class BuySell {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of elements");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int minPrice=arr[0];
        int maxProfit=0;
        int buy=0;
        int sell=0;
        for(int i=1;i<n;i++){
             int profit=arr[i]-minPrice;
             if(profit>maxProfit){
                maxProfit=profit;
                buy=minPrice;
                sell=arr[i];
             }
             if(arr[i]<minPrice){
                    minPrice=arr[i];
             }
        }

        System.out.printf("Best Trade Profit Rs %d (Buy @ Rs %d , Sell @ Rs %d)",maxProfit,buy,sell);
        
    }
}
