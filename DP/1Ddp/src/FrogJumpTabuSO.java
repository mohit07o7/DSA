import java.util.Scanner;

public class FrogJumpTabuSO {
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
        int prev1=0;
        int prev2=0;
        for (int i = 1; i <n; i++) {
            int jump1=prev1+Math.abs(arr[i]-arr[i-1]);
            int jump2=Integer.MAX_VALUE;
            if(i>1){
                jump2=prev2+Math.abs(arr[i]-arr[i-2]);
            }
            int curr=Math.min(jump1,jump2);
            prev2=prev1;
            prev1=curr;

        }
        return prev1;
    }

}
