import java.util.Arrays;
import java.util.Scanner;

public class FrogJumpMEMO {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }

    private static int solve(int[] arr) {
        int n=arr.length;
        int[] dp=new int[arr.length];
        Arrays.fill(dp,-1);
        return memo(arr,dp,n-1);
    }

    private static int memo(int[] arr, int[] dp, int i) {
    if (i==0){
        return 0;
    }
    if(dp[i]!=-1){
        return dp[i];
    }
    int jump1=memo(arr, dp, i-1)+Math.abs(arr[i]-arr[i-1]);
    int jump2=Integer.MAX_VALUE;
    if(i>1){
        jump2=memo(arr, dp, i-2)+Math.abs(arr[i]-arr[i-2]);
    }
    dp[i]=Math.min(jump1,jump2);
    return dp[i];
    }

}
