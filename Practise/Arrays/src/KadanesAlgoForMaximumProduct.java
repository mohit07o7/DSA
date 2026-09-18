import java.util.Scanner;

public class KadanesAlgoForMaximumProduct {

        static void main() {
            Scanner sc =new Scanner(System.in);
            int n=sc.nextInt();
            int[] arr=new int[n];
            for (int i = 0; i < n; i++) {
                arr[i]= sc.nextInt();
            }
            System.out.println(solve(arr));
        }

        private static int solve(int[] arr) {
            int mine=arr[0];
            int maxe=arr[0];
            int ans=arr[0];
            for (int i = 1; i < arr.length; i++) {
                int b1=arr[i];
                int b2=mine*arr[i];
                int b3=maxe*arr[i];
                mine=Math.min(b1,Math.min(b2,b3));
                maxe=Math.max(b1,Math.max(b2,b3));
                ans=Math.max(ans,Math.max(mine,maxe));
            }
            return  ans;
        }
    }


