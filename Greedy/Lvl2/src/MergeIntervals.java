import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MergeIntervals {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[][] interval=new int[n][2];
        for (int i = 0; i < n; i++) {
            interval[i][0]=sc.nextInt();
            interval[i][1]=sc.nextInt();
        }
        for(int [] arr:merge(interval)){
            System.out.println(Arrays.toString(arr));
        }
    }

    private static List<int[]> merge(int[][] interval) {
        Arrays.sort(interval,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> result= new ArrayList<>();
            int start= interval[0][0];
            int end=interval[0][1];
            for (int i = 1; i < interval.length ; i++) {
                if(interval[i][0]<=end){
                end=Math.max(end,interval[i][1]);
                }
                else{
                    result.add(new int[]{start,end});
                    start=interval[i][0];
                    end=interval[i][1];
                }
            }
            result.add(new int[]{start,end});
        return result;
    }

}
