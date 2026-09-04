import java.util.Scanner;

public class jumpGame2Greedy {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));;
    }

    private static int solve(int[] arr) {
        int l=0,r=0;
        int count=0;
        int farthest=Integer.MIN_VALUE;
        while (r< arr.length){
            for (int i = l; i <r+1 ; i++) {
                farthest=Math.max(farthest,arr[i]+i);
            }
            l=r;
            r=farthest;
            count++;
        }
        return count;
    }

}
