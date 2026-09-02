import java.util.Arrays;
import java.util.Scanner;

public class Boatstosavelife {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int s= sc.nextInt();
        int[] arrs= new int[s];
        int t= sc.nextInt();
        int[] arrt= new int[t];
        for (int i = 0; i <s ; i++) {
            arrs[i]= sc.nextInt();
        }

        System.out.println(solve(arrs,t));
    }

    private static int solve(int[] arrs, int t) {
        int n = arrs.length;
        Arrays.sort(arrs);
        int i = 0;
        int j = n - 1;
        int count = 0;
        while (i <= j) {
            if (arrs[i] + arrs[j] <= t) {
                i++;
                j--;
            } else {
                j--;
            }
            count++;
        }
            return count;

    }
}
