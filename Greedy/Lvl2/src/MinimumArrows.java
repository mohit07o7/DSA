import java.util.Arrays;
import java.util.Scanner;

public class MinimumArrows {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[][] interval=new int[n][2];
        for (int i = 0; i < n; i++) {
            interval[i][0]=sc.nextInt();
            interval[i][1]=sc.nextInt();
        }
        System.out.println(findMinArrowShots(interval));
    }

    private static int findMinArrowShots(int[][] points) {
        int count=1;
        int [] prev=points[0];
        Arrays.sort(points,(a,b)->Integer.compare(a[0],b[0]));
        for (int i = 1; i < points.length ; i++) {
         int currsp=points[i][0];
         int currep=points[i][1];
         int prevsp=prev[0];
         int prevep=prev[1];
         if(currsp>prevep){
             count++;
             prev=points[i];
         }
         else{
             prev[0]=Math.max(prevsp,currsp);
             prev[1]=Math.min(prevep,currep);
         }
        }
        return count;
    }

}
