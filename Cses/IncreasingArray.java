
import java.util.Scanner;

public class IncreasingArray {
    public  static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        long count=0;
        int prev= sc.nextInt();
        for (int i = 1; i < n; i++) {
            int curr = sc.nextInt();
            if(curr<prev){
                count+=(long)prev-curr;
            }else{
                prev=curr;
            }
        }
        System.out.println(count);
    }
}
