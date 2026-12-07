package com.codingchallanges.array.string;

import static java.lang.System.Logger.Level.INFO;

// April 2025 interview
// Write a function that coverts string "DDDTTYYDD" to string "3D2T2Y2D"
// Single occurrences should represent without the number, so "Z" should be "Z", not "1Z"

public class StringCompressor {
    private static final System.Logger LOGGER = System.getLogger(StringCompressor.class.getName());

    public static void main(String[] args) {

        LOGGER.log(INFO, String.valueOf(stringCompressor("DDDTTYYDD")));
        LOGGER.log(INFO, String.valueOf(stringCompressor("Z")));
        LOGGER.log(INFO, String.valueOf(stringCompressor("ZDDDTTZYYDDZ")));
        LOGGER.log(INFO, String.valueOf(stringCompressor("")));
    }

    private static String stringCompressor(String s) {

        StringBuilder compressed = new StringBuilder();
        char prev = 0;
        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            if (prev != s.charAt(i)) {
                if (count != 0) compressed.append(count == 1 ? "" : count).append(prev);
                prev = s.charAt(i);
                count = 1;
            } else {
                count++;
            }
        }

        if (count != 0) compressed.append(count == 1 ? "" : count).append(prev);

        return compressed.toString();
    }

}
