import java.util.Scanner;

public class subsetsum {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int m= sc.nextInt();
        int n= sc.nextInt();
        int dp[][]=new int[m][n];
        System.out.println(solve(m,n,dp));
    }

    private static int solve(int row, int col, int[][] dp) {
        dp[0][0]=1;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if(i==0 && j==0){
                    continue;
                }
                int right=0;
                int left=0;
                if(i>0){
                    right=dp[i-1][j];
                }
                if(left>0){
                    left=dp[i][j-1];
                }
                dp[i][j]=left+right;
            }
        }
        return dp[row-1][col-1];
    }
}
