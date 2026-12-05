package strings_level_2;

import java.util.Scanner;

public class StringSplit {

    public static int findLength(String text) {
        int count = 0;

        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }

        return count;
    }

    public static String[] splitText(String text) {
        int length = findLength(text);
        int wordCount = 0;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ' && (i == 0 || text.charAt(i - 1) == ' ')) {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        String word = "";

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ') {
                word += text.charAt(i);
            } else if (!word.isEmpty()) {
                words[wordIndex++] = word;
                word = "";
            }
        }

        if (!word.isEmpty()) {
            words[wordIndex] = word;
        }

        return words;
    }

    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = input.nextLine();

        String[] result1 = splitText(text);
        String[] result2 = text.trim().isEmpty() ? new String[0] : text.trim().split("\\s+");

        System.out.println("User-defined words:");

        for (String word : result1) {
            System.out.println(word);
        }

        System.out.println("Built-in words:");

        for (String word : result2) {
            System.out.println(word);
        }

        System.out.println("Arrays are equal: " + compareArrays(result1, result2));

        input.close();
    }
}