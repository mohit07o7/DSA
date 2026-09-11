import java.util.Scanner;
public class HouseRobber2Recursive {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.print(solve(arr));
    }
    private static int solve(int[] arr) {
        if(arr.length==1){
            return arr[0];
        }
        return  Math.max(recur(arr,0,arr.length-2),recur(arr,1,arr.length-1));
    }
    private static int recur(int[] arr, int start, int end) {
            if(end<start){
                return 0;
            }
            int n= arr.length;
            int jump=recur(arr,start,end-2)+arr[end];
            int njump=recur(arr,start,end-1);
            int maxmoney=Math.max(njump,jump);
        return maxmoney;
    }

}
