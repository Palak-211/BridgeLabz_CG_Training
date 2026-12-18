import java.util.*;
public class ClockAngleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the hour (1-12): ");
        int hour = sc.nextInt();
        System.out.print("Enter the minutes (0-59): ");
        int minutes = sc.nextInt();
        
        if (hour < 1 || hour > 12 || minutes < 0 || minutes > 59) {
            System.out.println("Invalid input. Please enter valid hour and minutes.");
            return;
        }
        System.out.printf("Time entered: %02d:%02d%n", hour, minutes);

        double hourAngle = (hour % 12) * 30 + (minutes * 0.5);
        double minuteAngle = minutes * 6;

        double angle = Math.abs(hourAngle - minuteAngle);
        if(angle>180){
            angle=360-angle;
        }
        

        System.out.printf("The smaller angle between the hour and minute hands is: %.1f degrees%n",angle);
    }
}
