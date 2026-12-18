import java.util.*;
public class NextDayDateRolloverCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the day: ");
        int day = sc.nextInt();
        System.out.print("Enter the month: ");
        int month = sc.nextInt();
        System.out.print("Enter the year: ");
        int year = sc.nextInt();
       

        if (year < 1 || month < 1 || month > 12 || day < 1) {
            return;
        }
         System.out.printf("Current Date: %02d-%02d-%04d%n", day, month, year);
        int daysInMonth;
        if(month==2){
            if(year%4==0 && (year%100!=0 || year%400==0)){
                daysInMonth=29;
            }
            else{
                daysInMonth=28;
            }
        }
        else if(month==4 || month==6 || month==9 || month==11){
            daysInMonth=30;
        }
        else{
            daysInMonth=31;
        }
        if(day<daysInMonth){
            day++;
        }
        else{
            day=1;
            month++;
            if(month==12){
                month=1;
                year++;
            }

            }
    
        System.out.printf("Next Day Date: %02d-%02d-%04d%n", day, month, year);
    }
}

