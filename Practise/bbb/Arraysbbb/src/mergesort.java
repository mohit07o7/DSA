import java.util.Arrays;
import java.util.Scanner;

public class mergesort {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] =new int[n];
        for (int i = 0; i <n ; i++) {
           arr[i]= sc.nextInt();
        }
        int[] temp=new int[n];
        int low=0;
        int high=n-1;
        divide(arr,temp,low,high);
        System.out.println(Arrays.toString(arr));
    }

    private static void divide(int[] arr,int[] temp,int low,int high) {
     if(low>=high){
     return;
    }
     int mid=low+(high-low)/2;
     //1.sort the left half  2.sort the right half 3.Merge the both sorted half
     divide(arr, temp, low, mid);
     divide(arr, temp, mid+1, high);
     merge(arr,temp,low,mid,high);
     }

    private static void merge(int[] arr, int[] temp, int low, int mid, int high) {
    int n= arr.length;
           int i=low;
           int j=mid+1;
           int k=low;
            while(i<=mid && j<=high){
             //i,j compare and increment any of those also increment k after that
            if(arr[i]<=arr[j]){
                temp[k]=arr[i];
                i++;
            }else{
                temp[k]=arr[j];
                j++;
            }
            k++;
            }
            //while comparing if the right part gets fininshed
            // and we are only left with the left part then
            // we can just put whatever is left on the left part
            while(i<=mid){
             temp[k]=arr[i];
             k++;
             i++;
            }
            //while comparing if the right part gets fininshed
            // and we are only left with the right part then
            // we can just put whatever is left on the right part
            while(j<=high){
                temp[k]=arr[j];
                j++;
                k++;
            }
            //now our temp array is completed and we need
            // the exact same array into our given array
            // so we just need to copy it and put it back into our original array
        for (int l = low; l <=high ; l++) {
            arr[l]=temp[l];
        }
    }
}
