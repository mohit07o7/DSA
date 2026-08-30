import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class FruitIntoBasket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(solve(arr));
    }

    private static int solve(int[] arr) {
        int i=0,j=0;
        int max=0;
        HashMap<Integer,Integer> map= new HashMap<>();
        int n= arr.length;
        while (j<n){
            map.put(arr[j],map.getOrDefault(arr[j],0)+1);
             if (map.size()>2) {
                while (map.size()>2){
                    int left=arr[i];
                    map.put(left,map.get(left)-1);
                    i++;
                    if(map.get(left)==0){
                        map.remove(left);
                    }
                }
            }
            max=Math.max(max,j-i+1);
            j++;
        }
        return max;
    }

}
