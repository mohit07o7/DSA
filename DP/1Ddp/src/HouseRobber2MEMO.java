import java.util.Arrays;
import java.util.Scanner;

public class HouseRobber2MEMO {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.print(solve(arr));
    }

    private static int solve(int[] arr) {
        int n= arr.length;
        if(arr.length==1){
            return arr[0];
        }
        int [] dp=new int[n];
        int [] dp1=new int[n];
        Arrays.fill(dp,-1);
        Arrays.fill(dp1,-1);
        return Math.max(memo(arr,dp,0,n-2),memo(arr,dp1,1,n-1));
    }

    private static int memo(int[] arr, int[] dp, int start, int end) {
        if(start>end){
            return 0;
        }
        if(dp[end]!=-1){
            return dp[end];
        }
        int pick=memo(arr, dp, start, end-2)+arr[end];
        int npick=memo(arr, dp, start, end-1);
        int maxrob=Math.max(pick,npick);
        dp[end]=maxrob;
        return dp[end];
    }

}
