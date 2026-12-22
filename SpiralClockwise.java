import java.util.*;
public class SpiralClockwise{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[][] spiral=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                spiral[i][j]=sc.nextInt();
            }
        }
        ArrayList<Integer> ans=new ArrayList<>();
        int top=0;
        int bottom=2;
        int left=0;
        int right=2;
        while(left<=right&&top<=bottom){
               for(int i=left;i<=right;i++){
                   ans.add(spiral[top][i]);
               }
               top++;
               for(int i=top;i<=bottom;i++){
                  ans.add(spiral[i][right]);
               }
               right--;
               if(top<=bottom){
               for(int i=right;i>=left;i--){
                ans.add(spiral[bottom][i]);
               }
               bottom--;
            }
               if(left<=right){
                for(int i=bottom;i>=top;i--){
                    ans.add(spiral[i][left]);
                }
                left++;}
            }
           for(int i=0;i<ans.size();i++){
                System.out.print(ans.get(i) + " ");
           }

        }

    }

