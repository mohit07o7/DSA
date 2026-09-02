import java.util.Scanner;

public class LemonadeChange {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        for (int i = 0; i < n; i++) {
        arr[i]= sc.nextInt();
        }
        System.out.println(solve(arr));
    }

    private static boolean solve(int[] arr) {
        int five=0;
        int ten=0;
        int n=arr.length;
        for(int bill:arr){
            if(arr[bill]==5){
                five++;
            }
            else if(arr[bill]==10){
                if(five>=1){
                    five--;
                }
                ten++;
            }
            else{
                if(ten>0 && five>0){
                    five--;
                    ten--;
                }
                if(five>=3){
                    five-=3;
                }
                else {
                    return false;
                }
            }
        }
        return true;
    }
}
