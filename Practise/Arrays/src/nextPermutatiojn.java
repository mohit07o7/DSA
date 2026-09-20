import java.util.Scanner;

public class nextPermutatiojn {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for (int i = 0; i < n; i++) {
            nums[i]= sc.nextInt();
        }
    }

    private static void solve(int[] nums) {
        // find the gola element
        int golaindex=-1;
        for (int i = nums.length-1; i >0 ; i--) {
            if(nums[i-1]<nums[i]){
                golaindex=i-1;
                break;
            }
        }
        // find the element which is just greater than the  gola element
        int swapEleind=golaindex;
        if(golaindex!=-1) {
            for (int i = nums.length - 1; i >= golaindex + 1; i--) {
                if (nums[i] > nums[golaindex]) {
                    swapEleind = i;
                    break;
                }
            }
            //swap the element with the gola element
            int temp = nums[golaindex];
            nums[golaindex] = nums[swapEleind];
            nums[swapEleind] = temp;
            //reverse the part of the numsay which is between the gola_element the swap index element
            int i1 = golaindex + 1;
            int i2 = nums.length - 1;
            while (i1 < i2) {
                int temp1 = nums[i1];
                nums[i1] = nums[i2];
                nums[i2] = temp1;
                i1++;
                i2--;
            }
        }
        //if no gola element/index then reverse the whole numsay
        else {
        int i=0;
        int j= nums.length-1;
        while(i<j){
            int temp1 = nums[i];
            nums[i] = nums[j];
            nums[j] = temp1;
            i++;
            i--;
        }
        }

    }
}
