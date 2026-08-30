import java.util.*;

public class TopKfreq {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        int k= sc.nextInt();
        int[] ans=solve(arr,k);
        System.out.println(Arrays.toString(ans));
    }
    static int[] solve(int[] arr,int k){
    int n = arr.length;
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int ar:arr){
            map.put(ar,map.getOrDefault(ar,0)+1);
        }
        PriorityQueue<int[]> pq=new PriorityQueue<>(
                (a,b)->Integer.compare(a[0],b[0])
        );
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            int number= entry.getKey();
            int freq=entry.getValue();
            pq.offer(new int[]{freq,number});
            if(pq.size()>k){
                pq.poll();
            }
        }
        int[] ans= new int[k];
        for (int i = 0; i <k; i++) {
            ans[i]= pq.poll()[1];
        }
        return ans;
    }
}


