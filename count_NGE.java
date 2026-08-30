import java.util.Scanner;
import java.util.Arrays;
class Solution {
    public static int[] count_NGE(int arr[], int indices[]) {
        // code here
        int q= indices.length;
        int[] ans =new int[q];
        for(int qi=0;qi<q;qi++){
            int idx=indices[qi];
            int count =0;
            for(int i=idx+1;i<arr.length;i++){
                if(arr[i]>arr[idx]){
                    count++;
                }
            }
            ans[qi]=count;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr={3,4,2,7,5,8,10,6};
        int[] indices={0,5};
        int[] result =count_NGE(arr,indices);
        System.out.println(Arrays.toString(result));
    }
}
