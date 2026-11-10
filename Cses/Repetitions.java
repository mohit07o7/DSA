
import java.util.Scanner;

public class Repetitions {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String  s= sc.next();
        int count=1;
        int maxc=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
                maxc=Math.max(maxc,count);
            }else{
                count=1;
            }
        }
            System.out.print(maxc);
    }
}
