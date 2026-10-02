import java.util.Scanner;

public class koko {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int h= sc.nextInt();
        System.out.println(mink(arr,h));
    }

    private static int mink(int[] piles, int h) {
        int low=1;
        int high=0;
        for (int pile:piles){
        high=Math.max(pile,high);
        }
        int ans=high;
        while (low<=high){
            int k=low+(high-low)/2;
            int th=0;
            for (int pile:piles){
               th+=(pile-k+1)/k;//ceil func
            }
            if(th<=h){
                high=k-1;
                ans=k;
            }
            else{
                low=k+1;
            }
        }
        return ans;
    }
}
