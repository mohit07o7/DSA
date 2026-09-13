import java.util.Arrays;

class uniquepath {
        public int uniquepath(int m, int n) {
            int dp[][]=new int[m+1][n+1];
            for(int i=0;i<m;i++){
                Arrays.fill(dp[i],-1);
            }
            return solve(m-1,n-1,dp);
        }
        public int solve(int m,int n,int[][] dp){
            int count=0;
            //base case
            if(m==0 && n==0){
                return 1;
            }
            //outside
            if(m<0 || n<0){
                return 0;
            }
            if(dp[m][n]!=-1){
                return dp[m][n];
            }
            int right=solve(m-1,n,dp);
            int down=solve(m,n-1,dp);
            int sum=right+down;
            dp[m][n]=sum;
            return dp[m][n];
        }
    }

