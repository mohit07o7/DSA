import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;
public class MeetingRoom2 {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[][] interval=new int[n][2];
        for (int i = 0; i < n; i++) {
            interval[i][0]=sc.nextInt();
            interval[i][1]=sc.nextInt();
        }
        System.out.println(rooms(interval));
    }
    private static int rooms(int[][] interval) {
        Arrays.sort(interval,(a,b)->Integer.compare(a[0],b[0]));
        int n=interval.length;
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        for (int[] inter:interval){
            if(!pq.isEmpty() && inter[0]>= pq.peek()){
                pq.poll();
            }
            pq.add(inter[1]);
        }
        return  pq.size();
    }

}
