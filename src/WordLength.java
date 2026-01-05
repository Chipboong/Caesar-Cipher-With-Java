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
    public static void testCountWordsLength() {
        //This method will use to test the countWordLength.
        FileResource resource = new FileResource();
        int[] counts = new int[31];
        countWordLength(resource, counts);
        int Max = indexMax(counts);
        System.out.println("The most common word Length in this file is " + Max);
    }
    public static int indexMax(int[] value){
        int max = 0;
        for (int i = 0; i < value.length; i++) {
            if (value[i] > max) {
                max = value[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        testCountWordsLength();
    }
}
