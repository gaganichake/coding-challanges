package com.codingchallanges.array.sort;

import com.codingchallanges.array.Utility;

import java.util.Arrays;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;

/**
 * <a href="https://www.hackerrank.com/challenges/quicksort2/problem">quicksort2</a>
 * <p>
 * <a href="https://www.youtube.com/watch?v=SLauY6PpjW4">QuickSort</a>
 * <p>
 * Quick Sort is a Divide and Conquer algorithm
 */
public class QuickSort {
	private static final System.Logger LOGGER = System.getLogger(QuickSort.class.getName());

	public static void quickSort(int[] array) {

		quickSort(array, 0, array.length - 1);
	}

	private static void quickSort(int[] array, int left, int right) {

		if(left >= right) {
			return;
		}

		int mid = (left + right) / 2;

		int pivot = array[mid];LOGGER.log(DEBUG, () -> "Pivot: " + pivot);

		int partitionIndex  = partition(array, left, right, pivot);

		quickSort(array, left, partitionIndex-1);LOGGER.log(DEBUG, () -> "> " + Arrays.toString(array));

		quickSort(array, partitionIndex, right);LOGGER.log(DEBUG, () -> "> " + Arrays.toString(array));

	}

	private static int partition(int[] array, int left, int right, int pivot) {

		while(left <= right) {

			while(array[left] < pivot) {
				left++;
			}

			while(array[right] > pivot) {
				right--;
			}

			if(left <= right) {
				Utility.swap(array, left, right);
				left++;
				right--;
			}
		}

		return left;
	}

	public static void main(String[] args) {

//		Integer[] array = {7, 6, 5, 4, 3, 2, 1};
//
//		System.out.println(Utility.arrayToString(quickSort(array)));

		int[] array = {7, 3, 5, 1, 6, 2, 4};

		LOGGER.log(INFO, "Before: " + Arrays.toString(array));

		quickSort(array);

		LOGGER.log(INFO, "After: " + Arrays.toString(array));
	}
}
