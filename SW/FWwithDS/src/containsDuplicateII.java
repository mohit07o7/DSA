import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class containsDuplicateII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        System.out.println(solve(arr, k));
    }

    private static boolean solve(int[] arr, int k) {
        int i = 0, j = 0;
        int n = arr.length;
        HashSet<Integer> map= new HashSet<>();
        while (j < n) {
            //check
            if(map.contains(arr[j])){
             return true;
            }
            map.add(arr[j]);
            if(j-i+1>k){
                map.remove(arr[i]);
                i++;
            }
            j++;
            //window slide--->Map reduction
        }
        return false;
    }
}
