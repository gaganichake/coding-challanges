package com.codingchallanges.bitmanipulation;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;

/*
 * https://www.youtube.com/watch?v=eXWjCgbL01U
 * 
 * https://en.wikipedia.org/wiki/Bitwise_operation
 * 
 * Bit Manipulation reduces Space complexity
 */
public class LonleyInteger {
	private static final System.Logger LOGGER = System.getLogger(LonleyInteger.class.getName());

	public static int lonleyInteger(int[] array) {
		
		int result = 0;
		for(int value :  array) {
			result = result ^ value;
			LOGGER.log(DEBUG, String.valueOf(result));
		}
		return result;
	}
	
	public static void main(String[] args) {
		
		int[] array = {9, 1, 2, 3, 2, 9, 1, 7, 7};
		
		LOGGER.log(INFO, "A Lonley Integer nubmer is "+ lonleyInteger(array));

	}
}
