import java.util.Scanner;
public class SubsetSumProblem {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int sum= sc.nextInt();
        System.out.println(solve(arr,sum));
    }
     private static boolean solve(int[] arr, int sum) {
     int n= arr.length;
     int dp[]=new int[n];
     dp[0]=arr[0];
//    if(dp[n-1]==sum){
//        return true;
//    }
         // pick and not pick
    }
}
