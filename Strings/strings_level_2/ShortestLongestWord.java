package strings_level_2;

import java.util.Scanner;

public class ShortestLongestWord {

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
        int index = 0;
        String word = "";

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ') {
                word += text.charAt(i);
            } else if (!word.isEmpty()) {
                words[index++] = word;
                word = "";
            }
        }

        if (!word.isEmpty()) {
            words[index] = word;
        }

        return words;
    }

    public static String[][] getWordLengths(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }

        return result;
    }

    public static int[] findShortestLongest(String[][] words) {
        int shortest = 0;
        int longest = 0;

        for (int i = 1; i < words.length; i++) {
            int currentLength = Integer.parseInt(words[i][1]);

            if (currentLength < Integer.parseInt(words[shortest][1])) {
                shortest = i;
            }

            if (currentLength > Integer.parseInt(words[longest][1])) {
                longest = i;
            }
        }

        return new int[]{shortest, longest};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = input.nextLine();

        String[] words = splitText(text);
        String[][] wordLengths = getWordLengths(words);

        if (words.length == 0) {
            System.out.println("No words found.");
            input.close();
            return;
        }

        int[] result = findShortestLongest(wordLengths);

        System.out.println("Shortest Word: " + wordLengths[result[0]][0]);
        System.out.println("Longest Word: " + wordLengths[result[1]][0]);

        input.close();
    }
}