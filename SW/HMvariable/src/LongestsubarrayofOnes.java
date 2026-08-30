import java.util.Scanner;
public class LongestsubarrayofOnes {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int [] arr= new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println(solve(arr));
    }

    private static int solve(int[] arr) {
      int i=0,j=0,zeroc=0,max=0;
      while (j<arr.length){
          if(arr[j]==0){
              zeroc++;
          }
          while (zeroc>1){
              if(arr[i]==0){
                  zeroc--;
              }
              i++;
          }
          max=Math.max(max,j-i+1);
          j++;
      }
      return max;
    }
}
