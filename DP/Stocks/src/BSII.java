import java.util.Arrays;
import java.util.Scanner;

public class BSII {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();
        }
        int[][] dp = new int[n + 1][2];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        System.out.println(solve(arr, 0, 1, n, dp));
    }

     static int solve(int[] arr, int idx, int buy, int n, int[][] dp) {
        if (idx == n) {
            return 0;
        }
        if(dp[idx][buy]!=-1){
            return  dp[idx][buy];
        }
            if(buy==1){
                dp[idx][buy]=Math.max(-arr[idx]+ solve(arr, idx+1, 0, n, dp),solve(arr, idx+1, 1, n, dp));
            }else{
                dp[idx][buy]=Math.max(arr[idx]+solve(arr, idx+1, 1, n, dp),solve(arr, idx+1, 0, n, dp) );
            }

        return dp[idx][buy];
    }
}
