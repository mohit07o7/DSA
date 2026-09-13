import java.util.Arrays;
import java.util.Scanner;

public class ninjaTraining {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][3];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int[][]dp=new int[n][4];
        for (int j = 0; j <n; j++) {
        Arrays.fill(dp[j],-1);
        }
        System.out.println(solve(arr, n - 1, 3,dp));
    }


    private static int solve(int[][] arr, int day, int last,int [][]dp) {
        int n = arr.length;
        int maxi = 0;
        if (day == 0) {
            for (int i = 0; i < 3; i++) {
                if (i != last) {
                    maxi = Math.max(maxi, arr[0][i]);
                }
            }
            return dp[day][last]=maxi;
        }
            if(dp[day][last]!=-1){
                return dp[day][last];
            }
            for (int i = 0; i < 3; i++) {
                if (i != last) {
                     dp[day][last] = arr[day][i] + solve(arr, day - 1, i,dp);
                    maxi = Math.max(maxi, dp[day][last]);
                }
            }

            return dp[day][last]=maxi;
    }
}
