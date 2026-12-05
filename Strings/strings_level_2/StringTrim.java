package strings_level_2;

import java.util.Scanner;

public class StringTrim {

    public static int[] findTrimIndexes(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < text.length() && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end + 1};
    }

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

        System.out.print("Enter a string with spaces: ");
        String text = input.nextLine();

        int[] indexes = findTrimIndexes(text);

        String result1 = createSubstring(text, indexes[0], indexes[1]);
        String result2 = text.trim();

        System.out.println("User-defined result: [" + result1 + "]");
        System.out.println("Built-in result: [" + result2 + "]");
        System.out.println("Comparison: " + compareStrings(result1, result2));

        input.close();
    }
}
