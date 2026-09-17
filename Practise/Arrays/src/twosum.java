import java.net.Inet4Address;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class twosum {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(Arrays.toString(solve(arr,k)));
    }

    private static int[] solve(int[] arr, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if(map.containsKey(k-arr[i])){
                return  new int[]{map.get(k-arr[i]),i};
            }else{
               map.put(arr[i],i);
            }
        }
        return new int[]{-1,-1};
    }
}
