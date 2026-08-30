public class SB {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch =(char)('a'+i);
        builder.append(ch);

        }

        builder.deleteCharAt(12);
        System.out.println(builder.toString());
        builder.reverse();
        System.out.println(builder);
        builder.deleteCharAt(22);
        System.out.println(builder);

    }
}