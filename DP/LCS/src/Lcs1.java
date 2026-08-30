import java.util.Scanner;

public class Lcs1 {
    public  static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String a= sc.next();
        String b=sc.next();
        int n=a.length();
        int m=b.length();
        System.out.println(lcs(a,b,n,m));
    }
    public  static int lcs(String x,String y,int n,int m){
        if(n==0 || m ==0){
            return 0;
        }
        if(x.charAt(n-1)==y.charAt(m-1)){
            return  1+lcs(x,y,n-1,m-1);
        }else{
            return  Math.max(lcs(x,y,n-1,m),lcs(x,y,n,m-1));
        }
    }
}
