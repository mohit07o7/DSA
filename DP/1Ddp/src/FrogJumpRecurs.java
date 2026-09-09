
import java.util.Scanner;
public class FrogJumpRecurs {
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
        return recursive(arr, arr.length-1);
    }

    private static int recursive(int[] arr, int index) {
        if(index==0){
            return 0;
        }
     int jump1=recursive(arr,index-1)+Math.abs(arr[index]-arr[index-1]);
     int jump2=Integer.MAX_VALUE;
     if(index>1){
         jump2=recursive(arr,index-2)+Math.abs(arr[index]-arr[index-2]);
     }
     return Math.min(jump1,jump2);
    }

}
