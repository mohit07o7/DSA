import java.util.HashMap;
import java.util.Scanner;

public class LongestSubstringWithoutRepeatingCharacter {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s= sc.next();
        System.out.println(solve(s));
    }

    private static int solve(String s) {
    int i=0,j=0;
    int max=0;
    int l=s.length();
        HashMap<Character,Integer> map=new HashMap<>();
        while(j<l){
            //add till you find any wrong
            char ch=s.charAt(j);
            map.put(ch,map.getOrDefault(ch,0)+1);
            while(map.get(ch)>1){
                char left=s.charAt(i);
                map.put(left,map.get(left)-1);
                if(map.get(left)==0){
                    map.remove(left);
                }
                i++;
            }
            max=Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}
