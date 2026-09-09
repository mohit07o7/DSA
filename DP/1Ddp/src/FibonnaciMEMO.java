import java.util.Arrays;
import java.util.Scanner;

public class FibonnaciMEMO {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println(solve(n));
    }

    private static int solve(int n) {
        int [] dp= new int[n+1];
        Arrays.fill(dp,-1);
        return dpsolve(n,dp);
    }

    private static int dpsolve(int n,int[] dp) {
        if(n==0) return 0;
        if(n==1) return 1;
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n]=dpsolve(n-1,dp)+dpsolve(n-2,dp);
        return dp[n];
    }
}
