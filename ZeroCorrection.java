import java.util.*;
public class ZeroCorrection {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of rows");

        int m=sc.nextInt();
        System.out.println("Enter no. of columns");
        int n=sc.nextInt();
        int[][] arr=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int[] row=new int[m];
        int [] col=new int[n];
        for(int i=0;i<m;i++){
              for(int j=0;j<n;j++){
                  if(arr[i][j]==0){
                      row[i]=1;
                      col[j]=1;
                  }
              }
        }
        for(int i=0;i<m;i++){
              for(int j=0;j<n;j++){
                  if(row[i]==1||col[j]==1){
                    arr[i][j]=0;
                  }
              }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
