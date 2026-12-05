package strings_level_1;

import java.util.Scanner;

public class StringToCharArray {

    public static char[] getCharacters(String text) {
        char[] characters = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }

        return characters;
    }

    public static boolean compareArrays(char[] arr1, char[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.next();

        char[] arr1 = getCharacters(text);
        char[] arr2 = text.toCharArray();

        System.out.println("User-defined array: " + new String(arr1));
        System.out.println("Built-in array: " + new String(arr2));
        System.out.println("Comparison: " + compareArrays(arr1, arr2));

        input.close();
    }
}