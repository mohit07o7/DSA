import java.util.Arrays;
import java.util.Scanner;

public class AssignCookies {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int s= sc.nextInt();
        int[] arrs= new int[s];
        int t= sc.nextInt();
        int[] arrt= new int[t];
        for (int i = 0; i <s ; i++) {
            arrs[i]= sc.nextInt();
        }
        for (int j = 0; j <t ; j++) {
            arrt[j]= sc.nextInt();
        }
        System.out.println(solve(arrs,arrt));
    }

    private static int solve(int[] arrs, int[] arrt) {
        int s= arrs.length;
        int t= arrt.length;
        Arrays.sort(arrs);
        Arrays.sort(arrt);
        int i=0;
        int j=0;
        int count=0;
        while (i<s && j<t){
            if(arrs[i]<=arrt[j]){
                i++;
                j++;
                count++;
            }
                j++;
        }
        return count;
    }
}
