package com.codingchallanges.array.math;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;

/**
 * <a href="https://leetcode.com/problems/reverse-integer/">reverse-integer</a>
 * <p>
 * Given a signed 32-bit integer x, return x with its digits reversed.
 * If reversing x causes the value to go outside the signed 32-bit integer
 * range [-231, 231 - 1], then return 0
 */
public class ReverseInteger {
	private static final System.Logger LOGGER = System.getLogger(ReverseInteger.class.getName());

	public static int reverse(int x) {

		LOGGER.log(DEBUG, "Input = " + x);

		   int rev = 0;

		   while(x != 0) {

			   if(rev * 10L > Integer.MAX_VALUE) {
				   throw new IllegalArgumentException("Overflow");
			   }

			   LOGGER.log(DEBUG, String.valueOf(x / 10 + " | " + x % 10 + " | " + rev * 10));
			   rev = rev * 10 + x % 10;
			   x = x / 10;
		   }

		   return rev;
	   }

	public static void main(String[] args) {

		LOGGER.log(INFO, "Output = " + reverse(-123456));
		LOGGER.log(INFO, "Output = " + reverse(1534236469));
	}

}
