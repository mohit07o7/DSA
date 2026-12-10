import java.util.Arrays;
import java.util.Scanner;

public class findmisrep {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println(Arrays.toString(findmisrepp(arr)));
    }
    private static int[] findmisrepp(int[] arr) {
        int repeat=-1;
        int miss=-1;
        for (int i = 1; i <= arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length ; j++) {
                if (arr[j] == i) {
                    count++;
                }
            }
                if (count == 2) {
                    repeat = i;
                    break;
                }

                if(count==0){
                    miss=i;
                    break;
                }

        }
        return new int[]{miss , repeat};
    }
}
