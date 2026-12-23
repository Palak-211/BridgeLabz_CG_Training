import java.util.*;
public class ProfitStreak {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements");
        int n=sc.nextInt();

        int[]arr=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        int max=arr[0];
        int cur=0;
        for(int i=1;i<n;i++){
               cur+=arr[i];
                if(cur>max) max=cur;
                if(cur<0) cur=0;
               }
        
        System.out.println("Streak total : "+ max);
    }
}
