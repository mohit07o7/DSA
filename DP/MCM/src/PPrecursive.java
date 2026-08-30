import java.util.Arrays;
import java.util.Scanner;

public class PPrecursive {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        String s=sc.next();
        int[][]dp= new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i],-1);
        }
        System.out.println(solve(s,0,n-1,dp));
    }
    private static int solve(String s, int i, int j,int [][]dp) {
        //base case
        if(i>=j){
            return 0;
        }
        if(isPalindrome(s,i,j)){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        //i ,j initialization
        int min=Integer.MAX_VALUE;
        for (int k = i; k <= j-1 ; k++) {
            if(isPalindrome(s,i,k)){
            int temp=1+solve(s,k+1,j,dp);
            min=Math.min(temp,min);
            }
        }
        dp[i][j]= min;
        return  dp[i][j];
    }
    private static boolean isPalindrome(String s,int i,int j){
    while(i<j){
        if(s.charAt(i)!=s.charAt(j)){
            return false;
        }
        i++;
        j--;
    }
    return true;
    }
}
