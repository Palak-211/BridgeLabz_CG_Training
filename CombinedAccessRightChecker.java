import java.util.*;
public class CombinedAccessRightChecker {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Permission Code");
        int code=sc.nextInt();
        String view="";
        String edit="";
        String delete="";
        if((code&1)!=0) view="YES";
        else view="NO";
        if((code&2)!=0) edit="YES";
        else edit="NO";
        if((code&4)!=0) delete="YES";
        else delete="NO";
        System.out.printf(" Code %d  -> View : %s | Edit : %s | Delete : %s",code,view,edit,delete);

        
 
    }
}
