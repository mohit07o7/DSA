import java.util.Scanner;
public class maxconsecutive1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        System.out.println(solve(arr, k));
    }

    private static int solve(int[] arr, int k) {
        int i = 0, j = 0, zeroc = 0, max = 0;
        while (j < arr.length) {
            if (arr[j] == 0) {
                while (zeroc > k) {
                    if (arr[i] == 0) {
                        zeroc--;
                    }
                    i++;
                }
            }
                max = Math.max(max, j - i + 1);
                j++;
        }
            return max;
    }
}


