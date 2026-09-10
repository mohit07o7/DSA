import javax.swing.*;
import java.util.Arrays;
import java.util.Scanner;

        public class FrogWithKJumpTABU {
        static void main() {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[]arr= new int[n];
            for (int i = 0; i < n; i++) {
                arr[i]= sc.nextInt();
            }
            int k=sc.nextInt();
            System.out.println(solve(arr,k,n-1));
        }

        private static int solve(int[] arr, int k,int index) {
            int[] dp=new int[arr.length];
            int n= arr.length;
            Arrays.fill(dp,-1);
            return memoized(dp,arr,k,n-1);
        }

    private static int memoized(int[] dp, int[] arr, int k, int index) {
            if(index==0){
                return 0;
            }
             if (dp[index]!=-1){
                 return dp[index];
             }
             int minjump= Integer.MAX_VALUE;
        for (int i = 1; i <=k; i++) {
            if(index-i>=0){
                int jump=memoized(dp, arr, k, index-i)+Math.abs(arr[index]-arr[index-i]);
                minjump=Math.min(minjump,jump);
            }
        }
        dp[index]=minjump;
        return dp[index];
    }

}

