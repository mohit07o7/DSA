import java.util.Arrays;
import java.util.Scanner;

public class reversePairs {
    public static int divide(int[] arr,int[] temp,int low,int high){
     if(low>=high) {
         return 0;
     }
     int count=0;
    int mid=low+(high-low)/2;
    count+=divide(arr,temp,low,mid);
    count+=divide(arr, temp, mid+1, high);
    count+=countp(arr,low,mid,high);
    merge(arr,temp,low,mid,high);
    return count;
    }
    public static void merge(int[] arr,int[] temp,int low,int mid,int high) {
        int i = low;
        int j = mid + 1;
        int k = i;
        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }
        while (j <= high) {
            temp[k] = arr[j];
            j++;
            k++;
        }
        for (int l = low; l <=high; l++) {
        arr[l]=temp[l];
        }
    }
    public  static  int countp(int[] arr,int low,int mid,int high){
    int count=0;
    int i=low;
    int j=mid+1;
        for (int i1=low;i1<=mid;i1++) {
            while(j<=high && 0.5*arr[i1]>arr[j]){
            count=count+j-mid-1;
            j++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[] =new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();
        }
        int[] temp=new int[n];
        int low=0;
        int high=n-1;
        int count=divide(arr,temp,0,n-1);
        System.out.println(count);
        System.out.println(Arrays.toString(arr));
    }
}
