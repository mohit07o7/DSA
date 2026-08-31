import java.util.Scanner;

public class CountNumberOfNiceSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }
    public static int subarray(int[] arr,int k){
     int i=0,j=0,oc=0,count=0;
     int n=arr.length;
     while (j<n){
         if(arr[j]%2!=0){
             oc++;
         }
         while (oc>k){
             if(arr[i]%2!=0){
                 oc--;
             }
             i++;
         }
         count+=j-i+1;
         j++;
     }
     return count;
    }
    public static  int solve(int[] arr,int k){
       return subarray(arr,k)-subarray(arr,k-1);
    }
}