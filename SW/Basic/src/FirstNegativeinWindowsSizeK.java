import java.util.*;
public class FirstNegativeinWindowsSizeK {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        System.out.println(solve(arr, k));
    }
    private static List<Integer> solve(int[] arr, int k) {
        List<Integer> res = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        int i = 0;
        int j = 0;
        while (j < arr.length) {
            if (arr[j] < 0) {
                q.offer(arr[j]);
            }
            if (j - i + 1 == k) {
                if (!q.isEmpty()) {
                    res.add(q.peek());
                } else {
                    res.add(0);
                }
                if (arr[i] < 0) {
                    q.poll();
                }
                i++;

            }
            j++;
        }
            return res;
    }
}
//Input: arr[] = [-8, 2, 3, -6, 10] , k = 2
//Output: [-8, 0, -6, -6]
//Explanation:
//Window [-8, 2] First negative integer is -8.
//Window [2, 3] No negative integers, output is 0.
//Window [3, -6] First negative integer is -6.
//Window [-6, 10] First negative integer is -6.