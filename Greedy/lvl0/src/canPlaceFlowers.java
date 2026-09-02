import java.util.Scanner;

public class canPlaceFlowers {
    static void main(){
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int []arr= new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.println(solve(arr,k));
    }

    private static boolean solve(int[] arr, int k) {
        int n=arr.length;
        for (int i = 0; i < n; i++) {
            if(arr[i]==0 && (i==0 || arr[i-1]==0) && (i==n-1 || arr[i+1]==0)){
              k--;
              arr[i]=1;
            }
        }
        return k<=0;
    }

}
