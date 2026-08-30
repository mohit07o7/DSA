package SWM;

import java.util.*;
public class SWmaximumpq {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }
    private static int[] solve(int[] arr, int k) {
    int i=0;
    int j=0;
    ArrayList<Integer> res= new ArrayList<>();
    PriorityQueue<Integer> pq= new PriorityQueue<>(Collections.reverseOrder());
    int n= arr.length;
    while (j< arr.length){
        pq.add(arr[j]);
          if(j-i+1<k){
              j++;
          } else if (j-i+1==k) {
              res.add(pq.peek());
          i++;
          j++;
          }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }

}
