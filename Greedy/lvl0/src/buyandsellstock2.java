import java.util.Scanner;

public class buyandsellstock2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }

    private static int solve(int[] arr) {
        int n=arr.length;
        int profit=0;
        for (int i = 0; i < n; i++) {
            if(arr[i]>arr[i-1]){
                profit+=arr[i-1]-arr[i];
            }
        }
        return profit;
    }

}
