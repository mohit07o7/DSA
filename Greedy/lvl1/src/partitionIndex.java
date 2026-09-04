import javax.security.auth.callback.CallbackHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class partitionIndex {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String s= sc.next();
        System.out.println(solve(s));
    }

    static List<Integer> solve(String s) {
        HashMap<Character,Integer> lIndex= new HashMap<>();
        for (int i = 0; i <s.length() ; i++){
            lIndex.put(s.charAt(i),i);
        }
        int start=0;
        int end=0;
        List<Integer> ans= new ArrayList<>();
        for (int i = 0; i <s.length(); i++) {
            end=Math.max(end,lIndex.get(s.charAt(i)));
            if(i==end){
                ans.add(end-start+1);
                start=i+1;
            }
        }
        return ans;
    }
}
