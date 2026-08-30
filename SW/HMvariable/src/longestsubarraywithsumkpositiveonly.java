import java.util.Scanner;
public class longestsubarraywithsumkpositiveonly{
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr= new int[n];
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }
    private static int solve(int[] arr, int k) {
    int i=0,j=0;
    int sum=0,msum=0;
    int n= arr.length;
    while(j<n){
        sum+=arr[j];
        if(sum<k){
          j++;
        }
        else if(sum==k){
          msum=Math.max(msum,sum);
          j++;
        }
        else {
            while (sum>k){
                sum-=arr[i];
                i++;
            }
            j++;
        }
    }
    return msum;
    }
}
