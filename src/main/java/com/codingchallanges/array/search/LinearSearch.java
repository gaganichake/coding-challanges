package com.codingchallanges.array.search;

import static java.lang.System.Logger.Level.INFO;

public class LinearSearch {
	private static final System.Logger LOGGER = System.getLogger(LinearSearch.class.getName());

	public static int linearSearch(int[] array, int k) {

		for (int i = 0; i < array.length; i++) {

			if (k == array[i]) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] arg) {

		int[] array = { 4, 7, 2, 56, 45, 10, 8, 9 };

		int lookup = 10;

		int index = linearSearch(array, lookup);

		if (index > 0)
			LOGGER.log(INFO, "The number " + lookup + " found at possition " + index);
		else
			LOGGER.log(INFO, "The number " + lookup + " not found at any possition");
	}
}
