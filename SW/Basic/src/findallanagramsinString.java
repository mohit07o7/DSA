import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class findallanagramsinString {
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.next();
        String p= sc.next();
        System.out.println(solve(s,p));
    }

    private static List<Integer> solve(String s, String p) {
        List<Integer> res= new ArrayList<>();
        HashMap<Character,Integer> patmap= new HashMap<>();
        HashMap<Character,Integer> wmap= new HashMap<>();
        int i=0;
        int j=0;
        for(char ch: p.toCharArray()){
            patmap.put(ch,patmap.getOrDefault(ch,0)+1);
        }
        int k=p.length();
        while(j<s.length()){
            char toputin=s.charAt(j);
            wmap.put(toputin,wmap.getOrDefault(toputin,0)+1);
            if(j-i+1<k){
                j++;
            } else if (j-i+1==k) {
                if(wmap.equals(patmap)){
                    res.add(i);//here i have to add the index of i
                }
                char left=s.charAt(i);
                wmap.put(left,wmap.get(left)-1);
                if (wmap.get(left)==0){
                    wmap.remove(left);
                }
                i++;
                j++;
            }
        }
        return  res;
    }
}
