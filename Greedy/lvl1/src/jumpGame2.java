import java.util.Scanner;

public class jumpGame2 {
    static void main(){
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int []arr= new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }
    private static int solve(int[] arr) {
    return func(arr,0,0);
    }

    private static int func(int[] arr, int index, int jumps) {
        //bc
        if (index >= arr.length-1) {
        return jumps;
        }
        int min=Integer.MIN_VALUE;
        for ( int i = 1; i <arr[index]+1 ; i++) {
            if(index+i<arr.length){
                min=Math.min(min,func(arr, index+i, jumps+1));
            }
        }
        return min;
    }

}
