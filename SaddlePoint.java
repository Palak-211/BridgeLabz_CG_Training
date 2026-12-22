import java.util.*;
public class SaddlePoint {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[][] grid=new int[3][3];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++)
              {
                grid[i][j]=sc.nextInt();
              }
        }
        boolean found=false;
        for(int i=0;i<grid.length;i++){
            int min=grid[i][0];
            int col=0;
            for(int j=1;j<grid[i].length;j++){
                if(grid[i][j]<min){
                    min=grid[i][j];
                    col=j;
                }
            }
            boolean saddle=true;
            for(int k=0;k<grid.length;k++){
                if(grid[k][col]>min) 
                {   saddle=false;
                    break;
                }
            }

            if(saddle){
                found=true;
                System.out.printf("Saddle Point :  %d ( Row : %d ,Column : %d)",min,i,col);
            }

        }
        if(found==false){
            System.out.println("No Saddle Point");
        }

    }
}
