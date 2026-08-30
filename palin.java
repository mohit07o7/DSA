
public class palin {
    public static void main(String[] args) {
        String str = "abcdcba";

        System.out.println(isPalindrome(str));
    }
        static boolean isPalindrome (String str){
        str =str.toLowerCase();
            for (int i = 0; i < str.length()/2; i++) {
                char start = str.charAt(i);
                char end = str.charAt(str.length() - i - 1);

                if (start != end) {
                    return false;
                }
                
            }
            return true;
        }
    }

//// Step 2: Split the string by one or more spaces
//String[] words = s.split("\\s+");
//
//// Step 3: Reverse the array
//        Collections.reverse(Arrays.asList(words));
//
//        // Step 4: Join with single space
//        return String.join(" ", words)