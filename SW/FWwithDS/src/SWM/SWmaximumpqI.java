package SWM;

import java.util.*;

public class SWmaximumpqI {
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
        int n= arr.length;
        int idx=0;
        int [] ans=new int[n-k+1];
        PriorityQueue<int[]> pq= new PriorityQueue<>(
                (a,b)->b[0]-a[0]);
        while(j<n){
            pq.offer(new int[]{arr[j], j});
            if(j-i+1<k){
                j++;
            } else if (j-i+1==k) {
            while(pq.peek()[1]<i){
                pq.poll();
            }
            ans[idx++]=pq.peek()[0];
            i++;
            j++;
            }
        }
        return  ans;
    }

}
