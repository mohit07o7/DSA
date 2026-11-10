import java.util.Scanner;
public class Lc1360 {
    //2019-06-29---->2019-06-30
    static void main() {
        Scanner sc=new Scanner(System.in);
        String s1 = sc.next();
        String s2= sc.next();
        System.out.println(diff(s1,s2));
    }
    private static int diff(String s1,String s2){
        return Math.abs(solve(s1)-solve(s2));
    }
    private static int solve(String s1) {
        int res=0;
        int year=Integer.parseInt(s1.substring(0,4));
        int month=Integer.parseInt(s1.substring(5,7));
        int day=Integer.parseInt(s1.substring(8,10));
        //year diff
        for(int y=1971;y<year;y++){
        res+=isleap(y) ? 366:365;
        }
        int months[]={31,28,31,30,31,30,31,31,30,31,30,31};
        if(isleap(year)){
        months[1]=29;
        }
        for (int i = 0; i <month-1 ; i++) {
            res+=months[i];
        }
        res+=day;
        return res;
    }
    private static boolean isleap(int year){
        return year%400 == 0 || (year %4==0 && year %100!=0);
    }
}
