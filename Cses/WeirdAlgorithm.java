
import java.util.Scanner;
public class WeirdAlgorithm {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n= sc.nextLong();
        solve(n);
    }

    private static void solve(long n) {
        while(n!=1){
            System.out.print(n+ " ");
            if(n%2!=0){
                n=n*3+1;
            }else{
                n=n/2;
                //add into array
            }
        }
        System.out.println(1);
    }
}
