import java.util.Scanner;

public class FrogWithKJumpsRecurse {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[]arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int k=sc.nextInt();
        System.out.println(solve(arr,k,n-1));
    }

    private static int solve(int[] arr, int k,int index) {
        int n= arr.length;
        if(index==0){
            return 0;
        }
        int jumpmin=Integer.MAX_VALUE;
        for (int i = 1; i <=k ; i++) {
            if (index-i>=0){
                int  jump1=solve(arr,k,index-i)+Math.abs(arr[index]-arr[index-i]);
                jumpmin=Math.min(jump1,jumpmin);

            }
        }
        return jumpmin;
    }

}


