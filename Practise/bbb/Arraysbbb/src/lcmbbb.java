import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;
public class lcmbbb{
    static void main() {
        Scanner sc=new Scanner(System.in);
        int x= sc.nextInt();
        int y= sc.nextInt();
        int num=Math.max(x,y);
        while(true){
            if(num%x==0 && num%y==0){
                System.out.println(num);
                break;
            }
        }
        System.out.println(x);
    }
}
