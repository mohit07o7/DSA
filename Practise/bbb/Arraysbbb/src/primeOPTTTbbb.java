import java.util.Scanner;
public class primeOPTTTbbb {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        boolean isPrime=true;
        if(n<=1) isPrime= false;
        for (int i = 2;i<=n/i;i++) {
        if(n%i==0){
            isPrime=false;
            break;
        }
        }
        System.out.println(isPrime);
    }
}
