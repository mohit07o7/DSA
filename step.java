import java.util.*;

public class step{

    public static int countLessThanSecondLargest(int[] arr) {
        /*
        Args:
            arr: array of integers
        Returns:
            count of elements less than the second largest element
        */          
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i] >largest) {
            largest=arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>secondLargest && arr[i]<largest);
            secondLargest=arr[i];
        }
        int count=0;
        for (int i = 0; i < arr.length ; i++) {
            if(arr[i]<secondLargest){
                count++;
            }
        }
        return  count;
        }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read input numbers from one line
        String[] input = sc.nextLine().split(",");
        int[] arr = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            arr[i] = Integer.parseInt(input[i]);
        }

        int result = countLessThanSecondLargest(arr);
        System.out.println(result);

        sc.close();
    }
}