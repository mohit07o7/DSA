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
        System.out.println(solve(task,k));
    }

    private static int solve(char[] task, int k) {
        int [] freq=new int[26];
        for (char c:task){
        freq[c-'A']++;
        }
        int maxf=0;
        for (int f:freq){
            maxf=Math.max(maxf,f);
        }
        int gaddhe=maxf-1;
        int idleslot=gaddhe*k;

        for (int i = 0; i <26 ; i++) {
            idleslot-=Math.min(gaddhe,freq[i]);
        }
        if (idleslot>0){
            return task.length+idleslot;
        }
        return task.length;
    }
}
