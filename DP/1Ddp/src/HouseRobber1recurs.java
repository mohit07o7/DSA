import java.util.Scanner;

public class HouseRobber1recurs {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr,n-1));
    }

    private static int solve(int[] arr,int index) {
        int n= arr.length;
        //pick &  not pick
        if(index<0){
            return 0;
        }
        int pick=arr[index]+solve(arr,index-2);
        int notpick=solve(arr,index-1);
        return Math.max(pick,notpick);
    }

}
