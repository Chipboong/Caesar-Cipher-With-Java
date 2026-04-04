# Caesar-Cipher-With-Java

A small Java project containing Caesar cipher encryption utilities, simple decryption helpers (frequency-analysis based), and a couple of string/word-processing exercises.

## Repository structure

- `src/CaesarCipher.java`  
  Caesar cipher encryption methods:
  - `encrypt(String input, int key)` – encrypts all letters with a single key (preserves case; non-letters unchanged).
  - `encryptOdd(String input, int key)` – encrypts only characters in odd positions (1st, 3rd, 5th, …).
  - `encryptWithTwoKeys(String input, int key1, int key2)` – encrypts odd positions with `key1` and even positions with `key2`.

- `src/CaesarBreaker.java`  
  Helper methods to *attempt* decrypting Caesar-encrypted text using letter-frequency analysis:
  - `decrypt(String encrypted)` prints candidate decryptions by assuming the most frequent letter in the ciphertext corresponds to one of `{a, e, o, t}`.
  - `decryptTwoKeys(String encrypted)` attempts a two-key Caesar decryption by splitting the message into halves (even/odd indices), guessing keys for each half, and printing combinations.
  
  **Note:** This code imports `edu.duke.FileResource` (Duke University Java course library). The class compiles only if that library is on your classpath.

- `src/WordLength.java`  
  Counts word lengths in a file using `edu.duke.FileResource`:
  - `countWordLength(FileResource resource, int[] count)`
  - `testCountWordsLength()` (interactive file selection via `FileResource`)
  
  **Note:** Also depends on the Duke `edu.duke` library.

- `src/wordPlay.java`  
  String utilities:
  - `isVowel(char ch)`
  - `replaceVowel(String phrase, char ch)`
  - `emphasize(String phrase, char ch)` – replaces occurrences of `ch` with `*` or `+` depending on position.
  
  Contains an empty `main(String[] args)`.

