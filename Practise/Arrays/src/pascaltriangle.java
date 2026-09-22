import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class pascaltriangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int k= sc.nextInt();
        List<List<Integer>> res = solve(k);
        for(int i = 0; i < res.size(); i++){
            for(int j = 0; j < res.get(i).size(); j++){
                System.out.print(res.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }

    private static List<List<Integer>> solve(int k) {
        //create a result list
        List<List<Integer>> res =new ArrayList<>();
        //run a for loop to add list into that list
        for (int i = 0; i <k; i++) {
            // we need to add a sublist which is then add
            List<Integer> sublist=new ArrayList<>();
            sublist.add(1);
        //run another loop to add into the sublist
            for (int j = 1; j < i; j++) {
                sublist.add(res.get(i-1).get(j-1)+res.get(i-1).get(j));
            }
            if(i>0){
                sublist.add(1);
            }
            res.add(sublist);
        }
        //add 1 to the list
        //return the list
        return res;
    }
}
