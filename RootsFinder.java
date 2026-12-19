import java.util.*;
public class RootsFinder {
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the coefficients of the quadratic equation (a, b, c):");
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();
        double discriminant=b*b-4*a*c;  
        if(discriminant>0){
            double root1=(-b+Math.sqrt(discriminant))/(2*a);
            double root2=(-b-Math.sqrt(discriminant))/(2*a);
            System.out.printf("The roots are real and different %nRoot1: %.2f and Root2: %.2f%n", root1, root2);
        }
        else if(discriminant==0){
            double root=-b/(2*a);
            System.out.printf("The roots are real and same %nRoot: %.2f%n", root);
        }
        else{
            System.out.println("The roots are complex and different.");
        }
    }

}
