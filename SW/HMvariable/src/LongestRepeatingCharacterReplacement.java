import java.util.HashMap;
import java.util.Scanner;

public class LongestRepeatingCharacterReplacement {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s= sc.next();
        int k= sc.nextInt();
        System.out.println(solve(s,k));
    }

    private static int solve(String s, int k) {
        int i=0,j=0;
        int l=s.length();
        int max=0;
        int maxfreq=0;
        HashMap<Character,Integer> map= new HashMap<>();
        while (j<l){
            char ch=s.charAt(j);
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxfreq=Math.max(maxfreq,map.get(ch));
            while(j-i+1-maxfreq>k){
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
        return  max;
    }

}
