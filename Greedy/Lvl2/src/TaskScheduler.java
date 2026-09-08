import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class TaskScheduler {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        char[] task=new char[n];
        for (int i = 0; i < n; i++) {
            task[i]=sc.next().charAt(0);
        }
        int k= sc.nextInt();
        System.out.println(leastInterval(task,k));
    }

    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char c : tasks) freq[c - 'A']++;
        Arrays.sort(freq);
        int maxVal = freq[25] - 1;          // gaps, based on the max
        int idleSlots = maxVal * n;
        for (int i = 24; i >= 0 && freq[i] > 0; i--) {  // skip index 25 = the max task
            idleSlots -= Math.min(freq[i], maxVal);
        }
        return idleSlots > 0 ? idleSlots + tasks.length : tasks.length;
    }}
