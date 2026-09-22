import java.util.HashMap;
import java.util.Scanner;

public class SubarraySumEqualsK {
    static void main() {
        Scanner sc=new Scanner(System.in);
     int n= sc.nextInt();
     int arr[]=new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }

    private static int solve(int[] arr, int k) {
       int n= arr.length;
       int res=0;
       int sum=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for (int i = 0; i < n; i++) {
            sum+=arr[i];
            if(map.containsKey(sum-k)){
                res+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return res;
    }

}
