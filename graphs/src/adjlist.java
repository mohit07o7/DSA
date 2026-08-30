import java.util.Scanner;

public class adjlist {
public static  void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int tsum= sc.nextInt();
    int[] arr= new int[n];
  for (int i = 0; i < n; i++) {
        arr[i]= sc.nextInt();
    }
    pf(tsum,arr);
    }

    private static void pf(int ts, int[] arr) {
    int sum=0;
        for (int i = 2 ; i*i <=ts; i++) {
            int power=0;
        while(ts%i==0){
            ts/=i;
            power++;
        }
        if(power>0){
            System.out.print(i+"^"+power+ " + ");
            sum+=arr[i]*power;
        }
        }
        if(ts>1){
            System.out.print(ts+"^1 ");
            sum+=arr[ts];
        }
        System.out.print("---->sum = " +sum);
    }
}
