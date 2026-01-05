public class CaesarCipher {
    public static String encryptOdd(String input, int key) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String enc = alphabet.substring(key, 26) + alphabet.substring(0, key);
        StringBuilder encrypted = new StringBuilder(input);
        for (int i = 0; i < input.length(); i++) {
            if((i + 1) % 2 == 1) {
                char currChar = encrypted.charAt(i);
                int index = alphabet.indexOf(currChar);
                if (Character.isUpperCase(currChar)) {
                    if (index != -1) {
                        char ch = enc.charAt(index);
                        encrypted.setCharAt(i, ch);
                    }
                }
                if (Character.isLowerCase(currChar)) {
                    String alphabetLowerCase = alphabet.toLowerCase();
                    String encLowerCase = enc.toLowerCase();
                    int lowerIndex = alphabetLowerCase.indexOf(currChar);
                    if (lowerIndex != -1) {
                        char ch1 = encLowerCase.charAt(lowerIndex);
                        encrypted.setCharAt(i, ch1);
                    }
                }
            }
        }
        return encrypted.toString();
    }
    public static String encrypt(String input, int key) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String enc = alphabet.substring(key, 26) + alphabet.substring(0, key);
        StringBuilder encrypted = new StringBuilder(input);
        for (int i = 0; i < input.length(); i++) {
            char currChar = encrypted.charAt(i);
            int index = alphabet.indexOf(currChar);
            if (Character.isUpperCase(currChar)) {
                if (index != -1) {
                    char ch = enc.charAt(index);
                    encrypted.setCharAt(i, ch);
                }
            }
            if (Character.isLowerCase(currChar)) {
                String alphabetLowerCase = alphabet.toLowerCase();
                String encLowerCase = enc.toLowerCase();
                int lowerIndex = alphabetLowerCase.indexOf(currChar);
                if (lowerIndex != -1) {
                    char ch1 = encLowerCase.charAt(lowerIndex);
                    encrypted.setCharAt(i, ch1);
                }
            }
        }
        return encrypted.toString();
    }

    public static String encryptWithTwoKeys(String input, int key1, int key2) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder encrypted = new StringBuilder(encryptOdd(input, key1));
        String enc = alphabet.substring(key2, 26) + alphabet.substring(0, key2);
        for (int i = 0; i < input.length(); i++) {
            if ((i + 1) % 2 == 0) {
                char currChar = encrypted.charAt(i);
                int index = alphabet.indexOf(currChar);
                if (Character.isUpperCase(currChar)) {
                    if (index != -1) {
                        char ch = enc.charAt(index);
                        encrypted.setCharAt(i, ch);
                    }
                }
                if (Character.isLowerCase(currChar)) {
                    String alphabetLowerCase = alphabet.toLowerCase();
                    String encLowerCase = enc.toLowerCase();
                    int lowerIndex = alphabetLowerCase.indexOf(currChar);
                    if (lowerIndex != -1) {
                        char ch1 = encLowerCase.charAt(lowerIndex);
                        encrypted.setCharAt(i, ch1);
                    }
                }
            }
        }
        return encrypted.toString();
    }

    public static void main(String[] args) {
            System.out.println(encrypt("aaaaa", 23));

        //System.out.println(encryptWithTwoKeys("At noon be in the conference room with your hat on for a surprise party. YELL LOUD!", 8, 21));
    }
}


