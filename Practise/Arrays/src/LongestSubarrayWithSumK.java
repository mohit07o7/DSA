import java.util.HashMap;
import java.util.Scanner;

public class LongestSubarrayWithSumK {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }

    private static int solve(int[] arr, int k) {
        //prefix sum and HashMap
        HashMap<Integer,Integer> map=new HashMap<>();
        int n= arr.length;
        int sum=0,maxl=0;
        for (int i = 0; i < n; i++) {
            sum+=arr[i];
            if(sum==k){
                maxl=i+1;
            }
            if(map.containsKey(sum-k)){
                maxl=Math.max(maxl,i-map.get(sum-k));
            }

            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        return maxl;
    }
}
