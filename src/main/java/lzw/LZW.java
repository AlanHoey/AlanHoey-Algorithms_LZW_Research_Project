package lzw;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LZW {
    private static final int FIRST_NEW_CODE = 256;

    public static List<Integer> compress(String input) {
        // Compression dictionary: phrase -> code
        Map<String, Integer> dictionary = new HashMap<>();
        for (int code = 0; code < FIRST_NEW_CODE; code++) {
            dictionary.put(String.valueOf((char) code), code);
        }

        List<Integer> codes = new ArrayList<>();
        int nextCode = FIRST_NEW_CODE;
        String phrase = "";

        for (char character : input.toCharArray()) {
            if (character >= FIRST_NEW_CODE) {
                throw new IllegalArgumentException("Use characters in the range 0–255.");
            }

            String longerPhrase = phrase + character;

            if (dictionary.containsKey(longerPhrase)) {
                phrase = longerPhrase;
            } else {
                codes.add(dictionary.get(phrase));
                dictionary.put(longerPhrase, nextCode);
                nextCode++;
                phrase = String.valueOf(character);
            }
        }

        // Output the final phrase when the input ends.
        if (!phrase.isEmpty()) {
            codes.add(dictionary.get(phrase));
        }

        return codes;
    }

    public static String decompress(List<Integer> codes) {
        if (codes.isEmpty()) {
            return "";
        }

        // Decompression dictionary: code -> phrase
        Map<Integer, String> dictionary = new HashMap<>();
        for (int code = 0; code < FIRST_NEW_CODE; code++) {
            dictionary.put(code, String.valueOf((char) code));
        }

        int nextCode = FIRST_NEW_CODE;
        String previousPhrase = dictionary.get(codes.getFirst());
        if (previousPhrase == null) {
            throw new IllegalArgumentException("Invalid first LZW code.");
        }

        StringBuilder output = new StringBuilder(previousPhrase);

        for (int index = 1; index < codes.size(); index++) {
            int code = codes.get(index);
            String phrase = dictionary.get(code);

            if (phrase == null) {
                if (code != nextCode) {
                    throw new IllegalArgumentException("Invalid LZW code: " + code);
                }

                // Special case: the encoder has just created this entry.
                phrase = previousPhrase + previousPhrase.charAt(0);
            }

            output.append(phrase);
            dictionary.put(nextCode, previousPhrase + phrase.charAt(0));
            nextCode++;
            previousPhrase = phrase;
        }

        return output.toString();
    }

    public static void main(String[] args) {
        String original = "ABABABA";
        List<Integer> codes = compress(original);

        System.out.println("Original: " + original);
        System.out.println("LZW codes: " + codes);
        System.out.println("Decoded: " + decompress(codes));
    }
}
