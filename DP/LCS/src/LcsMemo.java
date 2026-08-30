import java.util.Arrays;
import java.util.Scanner;
public class LcsMemo {
    static int[][]dp;
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();
        int n = a.length();
        int m = b.length();
         dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i],-1);
        }
            System.out.println(lcsmemoo(a, b, n, m));
    }
    static int lcsmemoo(String a, String b, int n, int m){
        if (n == 0|| m==0) {
            return 0;
        }
        if(dp[n][m]!=-1){
            return dp[n][m];
        }
        if(a.charAt(n-1)==b.charAt(m-1)){
            dp[n][m]=1+lcsmemoo(a, b, n-1, m-1);
        }else{
            dp[n][m]=Math.max(lcsmemoo(a, b, n-1, m),lcsmemoo(a, b, n, m-1));
        }
        return dp[n][m];
    }
}
