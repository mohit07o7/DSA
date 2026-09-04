import java.util.Scanner;

public class gasStation {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int[] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println(solve(arr, arr1));
        ;
    }

    private static int solve(int[] gas, int[] cost) {
        int totalgas = 0;
        int totalcost = 0;
        for (int tg : gas) {
            totalgas += tg;
        }
        for (int tc : cost) {
            totalcost += tc;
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