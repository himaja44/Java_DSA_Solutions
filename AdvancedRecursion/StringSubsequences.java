
public class StringSubsequences {

    static void generate(String str, int index, String current) {
        if (index == str.length()) {
            System.out.println(current);
            return;
        }

        // Include current character
        generate(str, index + 1, current + str.charAt(index));

        // Exclude current character
        generate(str, index + 1, current);
    }

    public static void main(String[] args) {
        String str = "abc";

        generate(str, 0, "");
    }
}
