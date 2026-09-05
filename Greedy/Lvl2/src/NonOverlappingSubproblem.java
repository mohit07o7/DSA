import java.util.Arrays;
import java.util.Scanner;

public class NonOverlappingSubproblem {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[][] interval=new int[n][n];
        for (int i = 0; i < n; i++) {
            interval[i][0]=sc.nextInt();
            interval[i][1]=sc.nextInt();
        }
        System.out.println(solve(interval));
    }

    private static int solve(int[][] interval) {
        int count=0;
        int lend=Integer.MIN_VALUE;
        Arrays.sort(interval,(a,b)->a[1]-b[1]);
        for (int[] inter:interval){
            if(inter[0]>=lend){
                lend=inter[1];
            }
            count++;
        }
        return count;
    }
}
