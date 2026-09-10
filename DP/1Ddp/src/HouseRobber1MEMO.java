import java.util.Arrays;
import java.util.Scanner;

public class HouseRobber1MEMO {
    static void main(String[] args) {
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
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return memo(arr,n-1,dp);
    }
    private static int memo(int[] arr, int index,int []dp) {
        int n= arr.length;
        if(index<0){
            return 0;
        }
        if(dp[index]!=-1){
            return dp[index];
        }
        int pick=memo(arr, index-2, dp)+arr[index];
        int notpick=memo(arr, index-1, dp);
        int maxi=Math.max(pick,notpick);
        dp[index]=maxi;
        return dp[index];
    }
}
