import java.util.Arrays;
import java.util.Scanner;

public class HOuseRobber2TABU {  static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int n= sc.nextInt();
    int[] arr= new int[n];
    for (int i = 0; i < n; i++) {
        arr[i]= sc.nextInt();
    }
    System.out.print(solve(arr));
}

    private static int solve(int[] arr) {
        int n = arr.length;
        if(n==1){
            return arr[0];
        }
        int[] dp = new int[n];
        int[] dp1 = new int[n];
        return 0;
    }
}
