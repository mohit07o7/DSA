import java.util.HashMap;
import java.util.Scanner;

public class permutationinString {
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String txt= sc.next();
        String pat= sc.next();
        System.out.println(solve(txt,pat));
    }

    private static int solve(String txt, String pat) {
        int k=pat.length();
        int i=0;
        int j=0;
        int count=0;
        HashMap<Character,Integer> patmap= new HashMap<>();
        HashMap<Character,Integer> wmap= new HashMap<>();
        for(char ch: pat.toCharArray()){
            patmap.put(ch,patmap.getOrDefault(ch,0)+1);
        }
        while (j<txt.length()){
            char c1=txt.charAt(j);
            wmap.put(c1,wmap.getOrDefault(c1,0)+1);
            //window naibana
            if (j-i+1 < k) {
                j++;
            }
            //window bangaya
            else if(j-i+1==k){
                if(wmap.equals(patmap)){
                    count++;
                }
                char left=txt.charAt(i);
                wmap.put(left,wmap.get(left)-1);
                if(wmap.get(left)==0){
                    wmap.remove(left);
                }
                i++;
                j++;
                //remove chat
            }
        }

        return count;
    }
}
