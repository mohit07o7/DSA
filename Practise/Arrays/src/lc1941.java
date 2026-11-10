import java.util.HashMap;
import java.util.Scanner;

public class lc1941 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        String  s= sc.next();
        System.out.println(solve(s));
    }

    private static boolean solve(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int num=map.get(s.charAt(0));
        for(int count:map.values()){
            if(count!=num){
                return  false;
            }
        }
        return true;
    }
}
