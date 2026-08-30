import java.util.Scanner;
public class Maxsumsubarrofsizek {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }
    private static int solve(int[] arr, int k) {
     int i=0;
     int j=0;
     int sum=0;
     int msum=0;
     while (j< arr.length){
         sum+=arr[j];
         if(j-i+1<k){
             j++;
         } else if (j-i+1==k) {
             msum=Math.max(sum,msum);
             sum-=arr[i];
             i++;
             j++;
         }
     }
     return  msum;
    }
}
