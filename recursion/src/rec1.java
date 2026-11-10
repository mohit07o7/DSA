import java.util.Scanner;

//print 1 to n and n to 1
public class rec1 {
    public static void rec2(){
        System.out.println(1);
        rec2();
    }

    public static void main(String[] args) {
       rec2();
    }

}