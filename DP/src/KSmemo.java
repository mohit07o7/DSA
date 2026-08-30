import java.util.Arrays;
import java.util.Scanner;

public class KSmemo {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int W= sc.nextInt();
        int[] wt=new int[n];
        for (int i = 0; i <n; i++) {
            wt[i]= sc.nextInt();
        }
        int[] val= new int[n];
        for (int i = 0; i < n; i++) {
            val[i]=sc.nextInt();
        }
        int[][] dp= new int[n+1][W+1];
        for (int[] row:dp){
            Arrays.fill(row,-1);
        }
        int ans=knapsack(n,W,wt,val,dp);
        System.out.println(ans);
    }

    private static  int knapsack(int n, int w, int[] wt, int[] val,int[][] dp) {
        //base case
        if(n==0 || w==0){
            return 0;
        }
        if(dp[n][w]!=-1){
            return dp[n][w];
        }
        if(wt[n-1]<=w){
            //take or not take
            dp[n][w]= Math.max(val[n-1]+knapsack(n-1,w-wt[n-1],wt,val,dp),knapsack(n-1,w,wt,val,dp));
        }
        else{
            dp[n][w]= knapsack(n-1,w,wt,val,dp);
        }
        return dp[n][w];
    }
}
