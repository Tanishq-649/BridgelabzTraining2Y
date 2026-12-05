package strings_level_1;

import java.util.Scanner;

public class StringSubstring {

    public static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.next();

        System.out.print("Enter starting index: ");
        int start = input.nextInt();

        System.out.print("Enter ending index: ");
        int end = input.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid indexes.");
            input.close();
            return;
        }

        String result1 = createSubstring(text, start, end);
        String result2 = text.substring(start, end);

        System.out.println("User-defined substring: " + result1);
        System.out.println("Built-in substring: " + result2);
        System.out.println("Comparison: " + compareStrings(result1, result2));

        input.close();
    }
}
