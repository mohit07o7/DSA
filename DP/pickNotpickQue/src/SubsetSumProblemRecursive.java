import java.util.Scanner;
public class SubsetSumProblemRecursive {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int sum= sc.nextInt();
        System.out.println(solve(arr,n-1,sum));
    }
     private static boolean solve(int[] arr,int index, int target) {
        int n= arr.length;
        if(target==0){
            return true;
        }
        if(index==0){
            return arr[0]==target;
        }
        boolean pick=false;
        if(arr[index]<=target){
            pick=solve(arr, index-1, target-arr[index]);
        }
        boolean npick=solve(arr, index-1, target);
        return pick || npick;
    }
}
