import java.util.*;

public class result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.nextLine();
        StringBuilder result = new StringBuilder();

        int i = 0;
        while (i < S.length()) {
            char ch = S.charAt(i);

            // Check for two consecutive special characters
            if ((ch == '$' || ch == '#') && (i + 1 < S.length()) && (S.charAt(i + 1) == '$' || S.charAt(i + 1) == '#')) {
                i += 2; // skip both special symbols

                int removed = 0;
                while (i < S.length() && removed < 2) {
                    char next = S.charAt(i);
                    if (next >= 'a' && next <= 'z') {
                        i++; // skip lowercase letter
                        removed++;
                    } else {
                        result.append(next); // keep other characters
                        i++;
                    }
                }

            } else if (ch == '$' || ch == '#') {
                i++; // skip the special symbol

                while (i < S.length()) {
                    char next = S.charAt(i);
                    if (next >= 'a' && next <= 'z') {
                        i++; // skip one lowercase letter
                        break;
                    } else {
                        result.append(next); // keep non-lowercase characters
                        i++;
                    }
                }
            } else {
                result.append(ch);
                i++;
            }
        }

        // Final clean-up: keep only lowercase letters and spaces
        String output = result.toString().replaceAll("[^a-z ]", "");
        System.out.println(output);
    }
}
