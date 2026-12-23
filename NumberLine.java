import java.util.*;
public class NumberLine {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
    System.out.println("Enter no.of elements");
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++)arr[i]=sc.nextInt();
    Arrays.sort(arr);
    int c=1;
    int max=1;
    for(int i=1;i<n;i++){
       if(arr[i]==arr[i-1]) continue;
       if(arr[i]==arr[i-1]+1)c+=1;
       else c=1;
       max=Math.max(max, c);
    }
    System.out.println("Longext Consecutive Run Length : "+max);
    }
}
