import edu.duke.*;
import java.io.*;
public class WordLength {
    public static void countWordLength(FileResource resource, int[] count) {
        //This program should count words from the  file and return the length of the words and number of word from the file
        int[] counts = count;
        for (String word : resource.words()) {
            word = word.toLowerCase();
            int wordLength = word.length();
            if (wordLength < 30) {
            if (!Character.isLetter(word.charAt(0))) {
                wordLength = wordLength -1;
            }
            if (!Character.isLetter(word.charAt(word.length()-1))) {
                wordLength = wordLength -1;
            }
            counts[wordLength] += 1;
            } else if (wordLength >= 30) {
                counts[30] += 1;
            }
        }
        for (int i = 0; i < 30; i++) {
            if (counts[i] != 0) {
                System.out.println("Word With " + i + " Length Has: " + counts[i]);
            }
        }
    }
    public static void testCountWords(FileResource resource, int[] counts) {
        //This method will use to test the countWordLength.

    }
    public static void main(String[] args) {
        FileResource resource = new FileResource();
        int[] counts = new int[30];
        countWordLength(resource, counts);
    }
}
