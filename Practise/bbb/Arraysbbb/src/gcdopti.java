import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;
public class gcdopti {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int x= sc.nextInt();
        int y= sc.nextInt();
        while(y!=0){
            int temp=y;
            y=x%y;
            x=temp;
        }
        System.out.println(x);
    }
}
