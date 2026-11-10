import java.util.Scanner;

  class GptReverse {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long k= sc.nextLong();
        System.out.println(solve(n,k));
    }

    private static long  solve(long n, long k) {
     long rem=0;
     long digis=0;
     if(n==0) return  0;
     while(n!=0){
         long ld=n%10;
         digis++;
         if(rem<Integer.MIN_VALUE/10 || (rem==Integer.MIN_VALUE/10 && ld>7)|| rem>Integer.MAX_VALUE/10 || (rem==Integer.MIN_VALUE/10 && ld<-8)){
             return 0;
         }else{
             rem=rem*10+ld;
         }
         n/=10;
         if(digis>k){
             return 0;
         }
     }
     return rem;
    }
}