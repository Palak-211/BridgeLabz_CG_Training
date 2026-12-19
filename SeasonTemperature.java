import java.util.*;
public class SeasonTemperature {
    public static void main(String[]args){w
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter season type (Summer-S /Winter-W");
        char season=sc.next().toLowerCase().charAt(0);
       System.out.println("Enter Temperature in Celsius");
       double temperature=sc.nextDouble();
       if(season=='s'){
       if(temperature>28){
        System.out.printf("Season : Summer | Temp: %.2f -> Mode : High Cool",temperature);
       }
       else if(temperature>=23&&temperature<=28){
          System.out.printf("Season : Summer | Temp: %.2f -> Mode : Eco Cool",temperature);
       }
       else
        System.out.printf("Season : Summer | Temp: %.2f -> Mode : Fan Only",temperature);
    }
    else{
        if(temperature<16){
        System.out.printf("Season : Winter | Temp: %.2f -> Mode : High Heat",temperature);
       }
       else if(temperature>=16&&temperature<=22){
          System.out.printf("Season :  Winter | Temp: %.2f -> Mode : Eco Heat",temperature);
       }
       else
        System.out.printf("Season :  Winter | Temp: %.2f -> Mode : Fan Only",temperature);
    }
    }
}
