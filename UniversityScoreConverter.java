import java.util.*;
public class UniversityScoreConverter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter subject marks");
        double marks1=sc.nextDouble();
        double marks2=sc.nextDouble();
        double marks3=sc.nextDouble();
        double percentage=((marks1+marks2+marks3)/300)*100;
        double score=percentage/10;
        if(score>=8.5&& marks1>50 && marks2>50&& marks3>50 ){
            System.out.printf("Percentage : %.2f | Score : %.2f/10 | Standing : First Division with Distinction",percentage,score);
        }
        else if(score>=4.0){
            System.out.printf("Percentage : %.2f | Score : %.2f/10 | Standing : Pass",percentage,score);
        }
        else if(score<4.0||marks1<40||marks2<40||marks3<40){
            System.out.printf("Percentage : %.2f | Score : %.2f/10 | Standing : Fail",percentage,score);
        }

    }
}
