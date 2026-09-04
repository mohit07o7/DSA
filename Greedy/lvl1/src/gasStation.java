import java.util.Scanner;

public class gasStation {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println(solve(arr, arr1));
        ;
    }

    private static int solve(int[] gas, int[] cost) {
        int totalgas = 0;
        int totalcost = 0;
        for (int i = 0; i < gas.length; i++) {
            totalcost+=cost[i];
            totalgas+=gas[i];
        }
        if(totalgas<totalcost){
            return -1;
        }
         int start=0;
         int cg=0;
        for (int i = 0; i <gas.length ; i++) {
         cg+=gas[i]-cost[i];
         if(cg<0){
             start=i+1;
             cg=0;
         }
        }
        return start;
    }
}