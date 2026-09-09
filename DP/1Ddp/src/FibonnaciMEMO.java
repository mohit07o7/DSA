import java.util.Arrays;
import java.util.Scanner;

public class FibonnaciMEMO {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println(solve(n));
    }

    private static int solve(int n) {
        int [] dp= new int[n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp,-1);
        }
        return dpsolve(dp,n);
    }

    private static int dpsolve(int[] dp, int n) {
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n]=solve(n-1)+solve(n-2);
        return dp[n];
    }
}
