import java.util.Arrays;
import java.util.Scanner;

public class HouseRobber1TABU {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(memo(arr));
    }
    private static int memo(int[] arr) {
        int dp[]=new int[arr.length];
        dp[0]=arr[0];
        if(arr.length>1){
            dp[1]=Math.max(arr[0],arr[1]);
        }
        for (int index = 2; index < arr.length ; index++) {
            int pick=dp[index-2]+arr[index];
            int notpick=dp[index-1];
            int max=Math.max(pick,notpick);
            dp[index]=max;
        }
        return dp[arr.length-1];
    }
}
