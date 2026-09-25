import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class mergeIntervals {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int arr[][]=new int[n][2];
        for (int i = 0; i <n; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j]= sc.nextInt();
            }
        }
        System.out.println(Arrays.deepToString(solve(arr)));
    }

    private static int[][] solve(int[][] arr) {
        int n= arr.length;
        if(n<=1){
            return arr;
        }
        List<int[]> ans=new ArrayList<>();
        Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));
        int start=arr[0][0];
        int end=arr[0][1];
        for (int i = 1; i < n; i++) {
            int news=arr[i][0];
            int newe=arr[i][1];
            if(end>=news){
                end=Math.max(end,newe);
            }
            else{
                ans.add(new int[]{start,end});
                start=news;
                end=newe;
            }
        }
        ans.add(new int[]{start,end});
        return ans.toArray(new int[ans.size()][]);
    }
}
