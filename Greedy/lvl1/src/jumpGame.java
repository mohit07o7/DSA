import java.util.Scanner;

public class jumpGame {
    static void main(){
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int []arr= new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }

    private static boolean solve(int[] arr) {
        int n= arr.length;
        int max=0;
        for (int i = 0; i < n; i++) {
            if(i>max){
            return  false;
            }
            max=Math.max(max,i+arr[i]);

        }
        return  true;
    }

}
