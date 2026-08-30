import java.util.Arrays;
import java.util.Scanner;

public class KStopdown{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] wt=new int[n];
        for (int i = 0; i <n; i++) {
            wt[i]= sc.nextInt();
        }
        int sum= sc.nextInt();
        boolean[][] dp= new boolean[n+1][sum+1];
//        if(n==0 || w==0){
//        return 0;
//        } //change it to dp init...
        for (int i = 0; i <= n; i++) {
          dp[i][0]=true;
        }
        for (int i = 1; i <=n; i++) {
            for (int w1 = 1; w1 <=sum; w1++) {
                if(wt[i-1]<=w1){
                    //take or not take
                    dp[i][w1]= dp[i-1][w1-wt[i-1]]||dp[i-1][w1];
                } else{
                    dp[i][w1]=dp[i-1][w1];
                }
            }
        }
        System.out.println(dp[n][sum]);
        sc.close();
    }
}
