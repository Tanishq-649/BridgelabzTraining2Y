package strings_level_1;

import java.util.Scanner;

public class UppercaseConversion {

    public static String convertToUppercase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
            }

            result += ch;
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

        System.out.print("Enter complete text: ");
        String text = input.nextLine();

        String result1 = convertToUppercase(text);
        String result2 = text.toUpperCase();

        System.out.println("User-defined result: " + result1);
        System.out.println("Built-in result: " + result2);
        System.out.println("Comparison: " + compareStrings(result1, result2));

        input.close();
    }
}