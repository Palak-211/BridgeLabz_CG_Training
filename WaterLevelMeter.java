import java.util.*;
public class WaterLevelMeter {
    public static void main(String[] args){
  Scanner sc=new Scanner (System.in);
  System.out.println("Enter water used");
  double weight=sc.nextDouble();
  double ans=0;
  if(weight>0&&weight<=20){
   ans+= weight*15;
  }
  else if(weight>=21 &&weight<=50){
    ans+= (20*15) +(weight-20)*28;
  } 
  else {
    ans+= (20*15)+(30*28)+(weight-50)*42; 
  }
  double levy=0;
   double total=0;
  if(weight<15) total=ans-100;
  else{
      levy=0.12*ans;
      total=ans+levy;
  }
  System.out.printf(" Usage Charge : %.2f | Levy(12%%) : %.2f | Total Charge : %.2f", ans,levy,total);
 
  
}
}
