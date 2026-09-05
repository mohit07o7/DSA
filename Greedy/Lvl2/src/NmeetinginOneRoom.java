import java.util.Arrays;
import java.util.Scanner;

public class NmeetinginOneRoom {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        int[] arr1= new int[k];
        for (int i = 0; i < k; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr,arr1));
    }

    private static int solve(int[] arr, int[] arr1) {
        int n=arr1.length;
        int[][] meetings= new int[n][2];
        for (int i = 0; i <n ; i++) {
        meetings[i][0]=arr[i];
        meetings[i][0]=arr1[i];
        }
        Arrays.sort(meetings,(a,b)->a[1]-b[1]);
        int count=0;
        int lend=-1;
        for (int[] meeting:meetings){
            if(meeting[0]>lend){
                count++;
                lend=meeting[1];
            }
        }
        return count;
    }
}
