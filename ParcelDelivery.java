import java.util.*;

public class ParcelDelivery {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Is Fragile?");
        String fragile=sc.next();
        
        System.out.println("Is Perishable?");
        String perish=sc.next();

       System.out.println("Is Expresable?");
        String express=sc.next();

        System.out.println("Enter Distancs");
        double distance=sc.nextDouble();
        double score=0;
        if(Character.toLowerCase(fragile.charAt(0))=='y') score+=40;
      if(Character.toLowerCase(perish.charAt(0))=='y') score+=50;
      if(Character.toLowerCase(express.charAt(0))=='y') score+=30;
      if(distance>200) score+=20;
      String label="";
      if(score>=80) label="Tier-1 Urgent";
      else if(score>=40&&score<80)label="Tier-2 Fast";
      else if(score<40) label="Tier-3 Standard";
      System.out.printf("Priority Score : %.0f| Tier : %s",score,label);


    }
}
