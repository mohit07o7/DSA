import java.util.Scanner;

public class SubsetSumTABU {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int sum= sc.nextInt();
        System.out.println(solve(arr,n-1,sum,0));
    }
    private static boolean solve(int[] arr, int i, int sum,int csum) {
        int n= arr.length;
        Boolean dp[][] =new Boolean[n][sum+1];
        if(csum==sum){
            return true;
        }
        //0 se start
        //will go till the last idx n-1
        for (int index = 1; index < n-1; index++) {
            for (int tsum = 0; tsum <=sum ; tsum++) {

            }
        }
        return true;
    }
}
