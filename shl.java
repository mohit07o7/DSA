import java.util.Scanner;

class shl {
public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    int m= sc.nextInt();
    int n= sc.nextInt();

    int[][] revenue = new int[m][n];
    //take input
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            revenue[i][j]= sc.nextInt();
        }
    }
    //output
    for (int j = 0; j < n; j++) {
        int max=revenue[0][j];
        for (int i = 1; i < m; i++) {
        if(revenue[i][j]>max){
            max=revenue[i][j];
        }
        }
        System.out.println(max);
    }
    sc.close();
}
}