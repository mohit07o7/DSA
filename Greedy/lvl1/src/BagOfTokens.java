import java.util.Arrays;
import java.util.Scanner;

public class BagOfTokens {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        System.out.print(solve(arr,k));
    }

    private static int solve(int[] arr, int k) {
        int n= arr.length;
        int score=0;
        int maxscore=0;
        int i=0,j=n-1;
        Arrays.sort(arr);
        while(i<=j){
            if(arr[i]<=k){
                k-=arr[i];
                score++;
                maxscore=Math.max(score,maxscore);
                i++;
            }
            else if(score>0){
                score--;
                k+=arr[j];
                j--;
            }else{
                break;
            }
        }
        return maxscore;
    }

}
