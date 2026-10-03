import java.util.Scanner;
public class Shipindihhdays {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int day= sc.nextInt();
        System.out.println(dihdays(arr,day));
    }
    private static int dihdays(int[] weights, int day) {
    int low=0;
    int high=0;
    for (int weigh:weights ){
        low=Math.max(low,weigh);
        high+=weigh;
    }
    int ans=high;
    while (low<=high){
        int cap=low+(high-low)/2;
        int curw=0;
        int dayc=1;
        for (int weigh:weights){
            if(curw+weigh<=cap){
                curw+=weigh;
            }
            else{
            dayc++;
            curw=weigh;
            }
        }
        if(dayc<=day){
        high=cap-1;
        ans=cap;
        }
        else{
            low=cap+1;
        }
    }
    return ans;
    }
}
