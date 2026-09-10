import java.util.Scanner;

        public class FrogWithKJumpTABU {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[]arr= new int[n];
            for (int i = 0; i < n; i++) {
                arr[i]= sc.nextInt();
            }
            int k=sc.nextInt();
            System.out.println(solve(arr,k));
        }

        private static int solve(int[] arr, int k) {
            int[] dp=new int[arr.length];
            int n= arr.length;
            dp[0]=0;
            for (int index = 1; index <n ; index++) {
                int minjump=Integer.MAX_VALUE;
                for (int i = 1; i <=k; i++) {
                    if(index-i>=0){
                        int jump=dp[index-i]+Math.abs(arr[index]-arr[index-i]);
                        minjump=Math.min(minjump,jump);
                    }
                }
                    dp[index]=minjump;
            }
            return dp[n-1];
        }
}

