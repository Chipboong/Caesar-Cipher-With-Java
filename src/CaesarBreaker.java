public class CaesarBreaker {
    public int maxIndex(int[] vals){
        int maxDex = 0;
        for (int k=0; k<vals.length; k++) {
            if (vals[k] > vals[maxDex]) {
                maxDex = k;
            }
        }
        return maxDex;
    }
    public int[] countLetters(String message){
        String alph = "abcdefghijklmnopqrstuvwxyz";
        int[] counts = new int[26];
        for(int i=0; i<message.length(); i++){
            char ch = Character.toLowerCase(message.charAt(i));
            int dex = alph.indexOf(ch);
            if (dex != -1) {
                counts[dex] += 1;
            }
        }
        return counts;
    }
    public void decrypt(String encrypted) {
        //This method decrypt the encrypted message base on the frequencies of English letter including " A,E,O,T ". Might not be working with some cases since it is not a bruteforce.
        CaesarCipher cc = new CaesarCipher();
        int[] freqs = countLetters(encrypted);
        int maxDex = maxIndex(freqs);
        int[] freqAlph = {0, 4, 14, 19};
        for (int i : freqAlph ) {
            int dKey = maxDex - i;
            if (maxDex < i) {
                dKey = 26 - (i - maxDex);
            }
            System.out.println("Decrypted Message \"" + cc.encrypt(encrypted, 26 - dKey) + "\" with Key of: " + dKey);
        }
    }
    public String halfOfString(String encrypted,int start) {
        StringBuilder half = new StringBuilder();
        int newStart = start;
        if ( newStart % 2 == 0) {
            newStart = 0;
        } else if (newStart % 2 == 1) {
            newStart = 1;
        }
        for (int i = newStart; i < encrypted.length(); i++) {
            if (newStart == 0 && i % 2 == 0) {
                half.append(encrypted.charAt(i));
            }else if (newStart == 1 && i % 2 == 1){
                half.append(encrypted.charAt(i));
            }
        }
        return half.toString();
    }
    public int[] getKey(String s){
        int[] freqs = countLetters(s);
        int maxDex = maxIndex(freqs);
        int[] keys = new int[4];
        int j = 0;
        int[] freqAlph = {0, 4, 14, 19};
        for (int i : freqAlph ) {
            if (j < freqs.length) {
                int dKey = maxDex - i;
                if(maxDex>= i){
                    keys[j] = dKey;
                    j++;
                }else if (maxDex < i) {
                    dKey = 26 - (i - maxDex);
                    keys[j] = dKey;
                    j++;
                }

            }
        }
        return keys;
    }
    public String[] getHalfDecryptedMessage(String encrypted, int start){
        CaesarCipher cc = new CaesarCipher();
        String Half = halfOfString(encrypted,start);
        int[] HalfKey = getKey(Half);
        int j = 0;
        String[] decryptedHalf = new String[4];
        for (int i : HalfKey) {
            decryptedHalf[j] = cc.encrypt(Half, 26 - i);
            j++;
        }
        return decryptedHalf;
    }
    public void decryptTwoKeys(String encrypted) {
        String[] firstHalf = getHalfDecryptedMessage(encrypted,0);
        String[] secondHalf = getHalfDecryptedMessage(encrypted,1);
        String[] decryptedMessage = new String[16];
        int index = 0;
        for (String i : firstHalf) {
            for (String j : secondHalf) {
                StringBuilder decrypted = new StringBuilder();
                int messageLength = i.length() + j.length();
                int first = 0;
                int second = 0;
                for (int k = 0; k < messageLength; k++) {
                    if (k % 2 == 0) {
                        decrypted.append(i.charAt(first));
                        first++;
                    }else if (k % 2 == 1){
                        decrypted.append(j.charAt(second));
                        second++;
                    }
                }
                decryptedMessage[index] = decrypted.toString();
                index++;
            }

        }
        for (String i : decryptedMessage) {
            System.out.println(i);
        }
    }
//    public void testDecrypt(String encrypted) {
//        CaesarBreaker cb = new CaesarBreaker();
//        System.out.print(cb.decrypt(encrypted));
//    }
    public static void main(String[] args) {
        CaesarBreaker cb = new CaesarBreaker();
        cb.decryptTwoKeys("Gwpv c vbuq pvokki yfve iqqu qc bgbgbgbgbgbgbgbgbu");
    }
}
