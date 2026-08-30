import java.util.Scanner;

public class KSunb {
    static  int solve(int n,int[] wt,int[] val,int w){
        int[][] dp= new int[n+1][w+1];
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=w ; j++) {
                if(wt[i-1]<=j){
                    int take=val[i-1]+dp[i][j-wt[i-1]];
                    int ntake=dp[i-1][j];
                    dp[i][j]=Math.max(take,ntake);
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return  dp[n][w];
    }

    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //int[] wt,int[] val,int w,int n
        int n= sc.nextInt();
        int[]wt =new int[n];
        for (int i = 0; i < n; i++) {
             wt[i]= sc.nextInt();
        }
        int[] val= new int[n];
        for (int i = 0; i <n; i++) {
            val[i]= sc.nextInt();
        }
        int w= sc.nextInt();
        System.out.println(solve(n,wt,val,w));
    }
}
