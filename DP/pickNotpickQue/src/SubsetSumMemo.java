import java.util.Arrays;
import java.util.Scanner;
public class SubsetSumMemo {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int sum= sc.nextInt();
        System.out.println(solve(arr,n-1,sum));
    }
    private static boolean solve(int[] arr,int index, int target) {
        int n= arr.length;
        Boolean dp[][]= new Boolean[n][target + 1];
        return memo(arr,n-1,target,dp);
    }
    private static boolean memo(int[] arr,int index, int target,Boolean[][] dp) {
        int n= arr.length;
        if(target==0){
            return true;
        }
        if(index==0){
            return arr[0]==target;
        }

        if(dp[index][target]!=null){
            return dp[index][target];
        }
        boolean pick=false;
        if(arr[index]<=target){
            pick=memo(arr, index-1, target-arr[index],dp);
        }
        boolean npick=memo(arr, index-1, target,dp);
        dp[index][target]=pick || npick;
        return  dp[index][target];
    }

}
