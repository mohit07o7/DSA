import java.util.ArrayList;
import java.util.Scanner;
public class slidingsubarraybeauty {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i <n; i++) {
            arr[i]= sc.nextInt();
        }
        int k= sc.nextInt();
        int x= sc.nextInt();
        System.out.println(solve(arr,k,x));
    }
    private static int[] solve(int[] arr, int k, int x) {
        int n= arr.length;
        int[] freq= new int[51];
        ArrayList<Integer> ans= new ArrayList<>();
        int i=0;
        int j=0;
        while (j<n){
            //frq map check
            if(arr[j]<0){
              freq[Math.abs(arr[j])]++;
            }
            //window nahibana
            if(j-i+1<k){
                j++;
            }
            //window bangaya
            else if(j-i+1==k){
             int cnt=0;
                for (int l = 50; l >=1 ; l--) {
                cnt+=freq[l];
                if(cnt>=x){
                    ans.add(-l);
                }
                }
                if(cnt<x){
                    ans.add(0);
                }
                if(arr[i]<0){
                    freq[Math.abs(arr[i])]--;
                }
            }
            i++;
            j++;
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}
