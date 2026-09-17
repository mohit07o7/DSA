import java.util.Arrays;
import java.util.Scanner;

public class twosumGreedu {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(Arrays.toString(solve(arr,k)));
    }

    private static int[] solve(int[] arr, int k) {
        //only when array is sorted
        int n= arr.length;
        int i=0,j=n-1;
        while (i<j){
            if(k==arr[i]+arr[j]){
                return new int[]{i,j};
            }
            else if(k>arr[i]+arr[j]){
                i++;
            }
            else{
                j--;
            }
        }
        return new int[]{0,0};
    }

}
