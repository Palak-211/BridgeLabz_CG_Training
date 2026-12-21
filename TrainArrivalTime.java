import java.util.*;
public class TrainArrivalTime {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter hour");
        int hour=sc.nextInt();
        System.out.println("Enter minute");
        int minutes=sc.nextInt();
         System.out.println("Enter journey duration");
        int duration=sc.nextInt();
    
        int total=hour*60+minutes+duration;
        int day=total/1440;
        int remaining=total-1440;
        int newHour=remaining/60;
        int newMinutes= remaining%60;


        System.out.printf("Arraival Time : %02d:%02d (+%d day)",newHour,newMinutes,day);
    }
}
