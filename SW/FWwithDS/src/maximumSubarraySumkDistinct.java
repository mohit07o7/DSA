import java.util.HashMap;
import java.util.Scanner;

public class maximumSubarraySumkDistinct {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }

    private static long solve(int[] arr, int k) {
        int i=0;
        int j=0;
        long sum=0;
        long msum=0;
        int n=arr.length;
        HashMap<Integer,Integer> map= new HashMap<>();
        while(j<n){
            sum+=arr[j];
            map.put(arr[j],map.getOrDefault(arr[j],0)+1 );
            if(j-i+1<k){
             j++;
            } else if (j-i+1==k) {
                if(map.size()==k){
                    msum=Math.max(msum,sum);
                }
                sum-=arr[i];
                map.put(arr[i],map.get(arr[i])-1);
                if(map.get(arr[i])==0){
                    map.remove(arr[i]);
                }
            }
        }
        return msum;
    }
}
