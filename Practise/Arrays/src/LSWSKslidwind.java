import java.util.Scanner;

public class LSWSKslidwind {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }

    private static int solve(int[] arr, int k) {
        int sum=0,maxl=0;
        //uisng sliding window
        // shrink
        //update
        int i=0;
        int j=0;
        while(j< arr.length){
            sum+=arr[j];
            if(sum>k && i<=j){
                sum-=arr[i];
                i++;
            }
            if(sum==k){
                maxl=Math.max(maxl,j-i+1);
            }
            j++;
        }
        return maxl;
    }
}
