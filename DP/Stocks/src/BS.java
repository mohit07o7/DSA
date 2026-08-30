import java.util.Scanner;

public class BS {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr= new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr,n));
    }

    private static int solve( int[] arr,int n) {
    int costp=arr[0];
    int profit=0;
        for (int i = 1; i < n; i++) {
            int day1p=arr[i]-costp;
            profit=Math.max(profit,day1p);
             costp=Math.min(costp,arr[i]);
        }
        return  profit;
    }
}
