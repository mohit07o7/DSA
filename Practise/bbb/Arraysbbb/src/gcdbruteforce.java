import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;
public class gcdbruteforce {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int x= sc.nextInt();
        int y= sc.nextInt();
        for (int i =Math.min(x,y);i>=1 ; i--) {
            if(x%i==0 && y%i==0){
                System.out.println(i);
                break;
            }
        }
    }
}
