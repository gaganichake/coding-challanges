package com.codingchallanges.prefixsum;

import java.util.Arrays;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;

/**
 *
 * arrayMaxConsecutiveSum2
 * <p>
 * <a href="https://app.codesignal.com/interview-practice/task/dQD4TCunke2JQ98rj/description">arrayMaxConsecutiveSum2</a>
 * <p>
 * Given an array of integers, find the maximum possible sum you can get from one of its
 * contiguous subarrays. The subarray from which this sum comes must contain at least 1 element
 * <p>
 * Example:
 * For inputArray = [-2, 2, 5, -11, 6], the output should be
 * arrayMaxConsecutiveSum2(inputArray) = 7
 * <p>
 * The contiguous subarray that gives the maximum possible sum is [2, 5], with a sum of 7
 */
public class ArrayMaxConsecutiveSum2 {
	private static final System.Logger LOGGER = System.getLogger(ArrayMaxConsecutiveSum2.class.getName());

	// O(N) time, O(1) space - Kadane's algorithm
	static int arrayMaxConsecutiveSum2v2(int[] inputArray) {
		LOGGER.log(DEBUG, () -> "inputArray: " + Arrays.toString(inputArray));

		int currentSum = inputArray[0];
		int maxSum = inputArray[0];

		for (int i = 1; i < inputArray.length; i++) {
			// Either extend the current subarray or start a new one at i
			currentSum = Math.max(inputArray[i], currentSum + inputArray[i]);
			maxSum = Math.max(maxSum, currentSum);
		}

		return maxSum;
	}


	// O(N x N)
	static int arrayMaxConsecutiveSum2(int[] inputArray) {
		LOGGER.log(DEBUG, () -> "inputArray: " + Arrays.toString(inputArray));

		int maxSum = Integer.MIN_VALUE;
		int sum;
		int[] prefixSum = new int[inputArray.length + 1];

		for (int i = 0; i < inputArray.length; i++) {

			prefixSum[i + 1] = prefixSum[i] + inputArray[i];
		}

		LOGGER.log(DEBUG, () -> "prefixSum: " + Arrays.toString(prefixSum));

		for (int i = 0; i < inputArray.length; i++) {

			for (int j = i; j < inputArray.length; j++) {

//				sum = sumOfAll(i, j, inputArray);//This causes more execution time - O(N x N x N)

				sum = prefixSum[j + 1] - prefixSum[i];//replace with prefix sum technique - O(N x N)

				if (sum > maxSum) {
					maxSum = sum;
				}
			}
		}
		return maxSum;
	}

	@SuppressWarnings("unused")
	private static int sumOfAll(int i, int j, int[] inputArray) {

		int sum = 0;

		for (; i <= j; i++) {
			sum += inputArray[i];
		}
		return sum;
	}

	public static void main(String[] args) {

		LOGGER.log(INFO, "arrayMaxConsecutiveSum2()");
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2(new int[]{-2, 2, 5, -11, 6})));
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2(new int[]{5,-1,5})));
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2(new int[]{-3,-1,-2})));
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2(new int[]{7})));

		LOGGER.log(INFO, "arrayMaxConsecutiveSum2_v2()");
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2v2(new int[]{-2, 2, 5, -11, 6})));
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2v2(new int[]{5,-1,5})));
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2v2(new int[]{-3,-1,-2})));
		LOGGER.log(INFO, String.valueOf(arrayMaxConsecutiveSum2v2(new int[]{7})));

	}

}
