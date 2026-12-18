import java.util.*;
public class FreightCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Zone (N/S/E/W):");
        char zone = sc.next().toLowerCase().charAt(0);
        System.out.print("Enter the weight of the freight (in kg): ");
        double weight = sc.nextDouble();
        System.out.println("Enter Hazardous Material (Y/N):");
        char hazardous =  sc.next().toLowerCase().charAt(0);
        System.out.println("Enter Priority (Y/N):");
        char priority = sc.next().charAt(0);
        double base=0;
        if(zone=='n'){
            base=12;
        }
        else if(zone=='s')
        {
            base=15;
        }
        else if(zone=='e')
        {
            base=18;
        }
        else if(zone=='w')
        {
            base=14;
        }
        double baseCharge = base * weight;
        double heavyFee=0;
        if(weight>50){
             heavyFee=baseCharge*0.1;
        }
        double hazardousFee=0;
        if(hazardous=='y'){
            hazardousFee=500;
        }
        double total=baseCharge+heavyFee+hazardousFee;

        double priorityFee=0;
        if(priority=='y'){
            priorityFee=total*1.25;
        }
        System.out.printf("Base Charge: Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Freight Fee: Rs %.2f%n", heavyFee);
        System.out.printf("Hazardous Material Fee: Rs %.2f%n", hazardousFee);
        System.out.printf("Priority Total: Rs %.2f%n", priorityFee);
       
    }
}
