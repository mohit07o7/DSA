import java.util.Arrays;
import java.util.Scanner;

public class ninjatrainingTABU {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][3];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int[][]dp=new int[n][4];
        System.out.println(solve(arr, n - 1, 3,dp));
    }


    private static int solve(int[][] arr, int day, int last,int [][]dp) {
    int n= arr.length;
        for ( day = 0; day < 3; day++) {
            int maxi=0;
            for (last = 0; last <4 ; last++) {
                for (int i = 0; i <3 ; i++) {
                    if(i!=last){
                        int points=arr[day][last]+dp[day-1][i];
                        maxi=Math.max(maxi,points);
                }

                }
            }
        }
        return dp[n-1][3];
    }
}
