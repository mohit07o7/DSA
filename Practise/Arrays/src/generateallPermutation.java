import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class generateallPermutation {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }
    private static List<List<Integer>> solve(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        permut(arr,ans,0);
        return ans;
    }

    private static void permut(int[] arr, List<List<Integer>> ans, int idx) {
        //base case
        if(idx== arr.length){
            List<Integer> currans=new ArrayList<>();
            for (int i = 0; i < arr.length; i++) {
                currans.add(arr[i]);
            }
            ans.add(currans);
            return;
        }
        for (int i = idx; i < arr.length ; i++) {
        //swap1
            int temp=arr[i];
             arr[i]=arr[idx];
             arr[i]=temp;
        //recurse
            permut(arr, ans, idx+1);
        //swap2
            int temp1=arr[i];
            arr[i]=arr[idx];
            arr[i]=temp1;

        }
    }
}
