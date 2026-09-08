import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class InsertInterval {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[][] intervals=new int[n][2];
        for (int i = 0; i < n; i++) {
            intervals[i][0]=sc.nextInt();
            intervals[i][1]=sc.nextInt();
        }
        int[] interval= new int[2];
        interval[0]= sc.nextInt();
        interval[1]= sc.nextInt();
        System.out.println(Arrays.deepToString(solve(intervals,interval)));

    }
    public static  int[][] solve(int[][] intervals,int[] newinterval){
        int i=0;
        List<int[]> ans= new ArrayList<>();
        while (i< intervals.length && intervals[i][1]<newinterval[0]){
            //agar naya wala ka pehla element interval[i][1] se bada hua
            ans.add(intervals[i]);
            i++;
        }
        while (i< intervals.length && intervals[i][0]<=newinterval[1]){
            //agar naya wale
            newinterval[0]=Math.min(newinterval[0],intervals[i][0]);
            newinterval[1]=Math.max(newinterval[1],intervals[i][1]);
            i++;
        }
        ans.add(newinterval);
        while (i< intervals.length){
            ans.add(intervals[i]);
            i++;
        }
        return ans.toArray(new int[ans.size()][]);
    }

}
