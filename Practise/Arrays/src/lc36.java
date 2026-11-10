import java.util.Scanner;

public class lc36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = new char[9][9];

        // Input all 9 rows, e.g. 53..7....
        for (int i = 0; i < 9; i++) {
            String s = sc.next();

            for (int j = 0; j < 9; j++) {
                board[i][j] = s.charAt(j);
            }
        }
        sc.close();
    }
}
