import java.util.Scanner;

public class KadanesAlgo {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }

    private static int solve(int[] arr) {
        int best=arr[0];
        int ans=arr[0];
        for (int i = 1; i < arr.length; i++) {
            int b1=best+arr[i];
            int b2=arr[i];
            best=Math.max(b1,b2);
            ans=Math.max(ans,best);
        }
        return  ans;
    }
}
