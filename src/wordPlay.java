public class wordPlay {
    public static boolean isVowel(char ch) {
        String vowels = "aeiou";
        for (int i = 0; i < vowels.length(); i++) {
        if (Character.toLowerCase(ch) == vowels.charAt(i)) {
            return true;
            }
        }
        return false;
    }
    public static String replaceVowel(String phrase, char ch) {
        StringBuilder sb = new StringBuilder(phrase);
        for (int i = 0; i < phrase.length(); i++) {
            if (isVowel(phrase.charAt(i))) {
                sb.replace(i, i + 1, String.valueOf(ch));
            }
        }
        return sb.toString();
    }
    public static String emphasize(String phrase, char ch) {
        StringBuilder sb = new StringBuilder(phrase);
        for (int i = 0; i < phrase.length(); i++) {
            if (phrase.charAt(i) == ch) {
                if ((i +1) % 2 == 1) {
                    sb.replace(i, i + 1, "*");
                }else if ((i + 1) % 2 == 0) {
                    sb.replace(i, i + 1, "+");
                }
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
       // System.out.print(isVowel('A'));
       //System.out.println(replaceVowel("Hello World", '@'));
        System.out.println(emphasize("Mary Bella Abracadabra", 'a'));
    }
}