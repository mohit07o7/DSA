import java.util.Scanner;

public class findthesmallestdivisor {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int h= sc.nextInt();
        System.out.println(smalld(arr,h));
    }

    private static int smalld(int[] arr, int h) {
        int low=1;
        int n= arr.length;
        int high=n-1;
        for(int ar:arr){
            high=Math.max(ar,high);
        }
        int ans=-1;
        while (low<=high){
            int sum=0;
            int divisor=low+(high-low)/2;
            for (int arrrr:arr){
                sum+=(arrrr+divisor-1)/divisor;
            }
            if(sum<=h){
                ans=sum;
                high=divisor-1;
            }
            else{
                low=divisor+1;
            }
        }
        return ans;
    }
}
