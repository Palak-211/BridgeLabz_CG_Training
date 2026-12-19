import java.util.*;

public class LoanApprovalScreener {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
    System.out.println("Enter Credit Score");   
    int score=sc.nextInt();
    System.out.println("Enter Loan Amount");
    double amount=sc.nextDouble();
    System.out.println("Enter Total Debit Percentage");
    double debt=sc.nextDouble();
    String status="";
    String type="";
    String interest;


    if(score<600){
     status="Rejected";
    }
    else if((score>=600&&score<750)&&amount>=400000&&debt<=35){
        status="Approved";
        type="Standard";
        interest="11.5%";
        System.out.printf("Lona Decision: %s (%s, %s)%n", status, type, interest);
    }
     else if(score>=750&&amount>=400000&&debt<=40){
        status="Approved";

        type="Prime";
        interest="9.0%";
        System.out.printf("Lona Decision: %s (%s %s)%n", status, type, interest);
    }
    else {
        System.out.println("Lona Decision: Manual Review");
    }

    }
}
