import java.util.Scanner;

public class FrogJumpTABU {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }
    private static int solve(int[] arr) {
        int n= arr.length;
        int []dp=new int[n];
        dp[0]=0;
        for (int i = 1; i <n; i++) {
        int jump1=dp[i-1]+Math.abs(arr[i]-arr[i-1]);
        int jump2=Integer.MAX_VALUE;
        if(i>1){
            jump2=dp[i-2]+Math.abs(arr[i]-arr[i-2]);
        }
        dp[i]=Math.min(jump1,jump2);
        }
        return dp[n-1];
    }

}
