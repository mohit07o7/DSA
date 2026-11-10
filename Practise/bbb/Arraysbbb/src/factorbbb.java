import java.util.Scanner;
public class factorbbb {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int i= 1;
        for (i=1;i<=n/i;i++){
            if(n%i==0){
                System.out.println(i+" is a factor with ");
                if(i!=n/i){
                    System.out.println("-> "+n/i);;
                }
            }
        }
    }
}
