import java.util.*;
public class RectangleOverLapping {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first rectangle bootom-left coordinates");
        double x1=sc.nextDouble();
       double y1=sc.nextDouble();
        System.out.println("Enter  first rectangle top-right coordinates");
        double x2=sc.nextDouble();
        double y2=sc.nextDouble();
        System.out.println("Enter second rectangle bootom-left coordinates");
        double x3=sc.nextDouble();
        double y3=sc.nextDouble();
        System.out.println("Enter  second456789 rectangle top-right coordinates");
        double x4=sc.nextDouble();
        double y4=sc.nextDouble();
         double width=Math.min(x2, x4) - Math.max(x1, x3);
         double height= Math.min(y2, y4) - Math.max(y1, y3);
        double area=width*height;
    
        if(width>0&& height>0){
            System.out.printf("Zones Overalap : YES | Overlap area : %.2f sq.m",area);
        }
        else{
            System.out.print("No Overlap");
        }
         
    }
}
