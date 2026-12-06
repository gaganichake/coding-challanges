package com.codingchallanges.array.math;

import java.util.Arrays;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;

/**
 * Description:
 * You are given an array of integers 'digits' representing a non-negative integer.
 * For example, the integer 123 is represented as digits = [1, 2, 3].
 * The digits are stored such that the most significant digit is at the head of the list, and each element in the array contains a single digit.
 * You are tasked with incrementing the integer by one and returning the resulting array of digits.
 * Examples:
 * For dgits = [1, 2, 3], the output should be [1, 2, 4].
 * For digits = [1, 2, 9], the output should be [1, 3, 0].
 * for digits = [9, 9, 9], the output should be [1, 0, 0, 0].
 */
public class NextNumber {
    private static final System.Logger LOGGER = System.getLogger(NextNumber.class.getName());

    private static final String OUTPUT_FORMAT = "Output: %s";

    public static void main(String[] args) {

        int[] digits1 = {1, 2, 3};
        LOGGER.log(INFO, String.format(OUTPUT_FORMAT, Arrays.toString(nextNumber(digits1)))); // Output: [1, 2, 4]

        int[] digits2 = {1, 2, 9};
        LOGGER.log(INFO, String.format(OUTPUT_FORMAT, Arrays.toString(nextNumber(digits2)))); // Output: [1, 3, 0]

        int[] digits3 = {9, 9, 9};
        LOGGER.log(INFO, String.format(OUTPUT_FORMAT, Arrays.toString(nextNumber(digits3)))); // Output: [1, 0, 0, 0]
    }

    public static int[] nextNumber(int[] digits) {
        LOGGER.log(DEBUG, () -> "input: " + Arrays.toString(digits));

        int n = digits.length;
        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++; // This will also handle the case when the previous digit was 9, as it was set to 0 in the previous iteration
                return digits; // When at least one digit is less than 9, we can simply increment it and return the array
            }
            digits[i] = 0; // When the digit is 9, we set it to 0 and continue to the next digit
        }
        // When all digits are 9, we need to create a new array with an additional digit
        int[] newDigits = new int[n + 1]; // All elements are initialized to 0 by default
        newDigits[0] = 1;
        return newDigits;
    }
}
