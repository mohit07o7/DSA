import java.util.HashMap;
import java.util.Scanner;

public class SubarrayWithKdifferentInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }

    private static int subarray(int[] arr, int k) {
       int i=0,j=0;
       int max=0;
       int n= arr.length;
        HashMap<Integer,Integer> map= new HashMap<>();
        while (j<n){
            map.put(arr[j],map.getOrDefault(arr[j],0)+1 );
            if(map.size()>k){
                while (map.size()>k){
                   int left=arr[i];
                   map.put(left,map.get(left)-1);
                   if(map.get(left)==0){
                       map.remove(left);
                   }
                   i++;
                }
            }
            max+=j-i+1;
            j++;
        }
        return  max;
    }
    private static int solve(int []arr,int k){
       return subarray(arr,k)-subarray(arr, k-1);
    }


}
