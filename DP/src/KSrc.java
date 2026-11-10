import java.util.Scanner;

public class KSrc {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int W= sc.nextInt();
        int[] wt=new int[n];
        for (int i = 0; i <n; i++) {
            wt[i]= sc.nextInt();
        }
        int[] val= new int[n];
        for (int i = 0; i < n; i++) {
            val[i]=sc.nextInt();
        }

        int ans=knapsack(n,W,wt,val);
        System.out.println(ans);
    }

    private static   int knapsack(int n, int w, int[] wt, int[] val) {
        //base case
        if(n==0 || w==0){
            return 0;
        }
        //this case you have the authority to choose one
        if(wt[n-1]<=w){
            //take or not take
            return Math.max(val[n-1]+knapsack(n-1,w-wt[n-1],wt,val),knapsack(n-1,w,wt,val));
        }
        //you would not choose any
        else{
            return knapsack(n-1,w,wt,val);
        }
    }
}
