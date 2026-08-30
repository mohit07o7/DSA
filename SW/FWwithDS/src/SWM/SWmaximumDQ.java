package SWM;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class SWmaximumDQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        System.out.println(solve(arr, k));
    }

    private static int[] solve(int[] arr, int k) {
        //initialize deque
        int i = 0, j = 0;
        int idx = 0;
        int n = arr.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        while (j < n) {
            //remove the smallest and add the latest/largest
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[j]) {
                dq.removeLast();
            }
            dq.addLast(j);
            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {
                //remove the expired element/elements outside the window
                while (!dq.isEmpty() && dq.peekFirst() < i) {
                dq.removeFirst();
                }
                ans[idx++]=arr[dq.peekFirst()];
                i++;
                j++;
            }
            //return maximum

        }
        return ans;
    }

}
