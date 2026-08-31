import java.util.Scanner;

public class MinimumWIndowSubsequence {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s= sc.next();
        String t= sc.next();
        System.out.println(solve(s,t));
    }

    private static String solve(String s, String t) {
    int i=0,j=0;
    int count=0;
    int min=Integer.MAX_VALUE;
    int[] freq=new int[128];
    String ans="";
    for (char ch: t.toCharArray()){
    freq[ch]++;
    }
        for ( j = 0; j < s.length(); j++) {
            char c=s.charAt(j);
            if(freq[c]>0){
                count++;
            }
            freq[c]--;
            while (count==t.length()){
                if(j-i+1<min){
                    min=j-i+1;
                    ans=s.substring(i,j+1);
                }
                char left=s.charAt(i);
                freq[left]++;
                //removed
                //felt that now we are lack or we need freq[left] so count se bhi subtract
                if(freq[left]>0){
                    count--;
                }
                i++;
            }
        }
        return ans;
    }
}
