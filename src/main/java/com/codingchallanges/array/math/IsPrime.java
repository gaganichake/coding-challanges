package com.codingchallanges.array.math;

import static java.lang.System.Logger.Level.INFO;

public class IsPrime {
	private static final System.Logger LOGGER = System.getLogger(IsPrime.class.getName());

	// n is a prime number if it is not divisible by any number BETWEEN 1 and n (i.e. 2 though n-1)
	// 0 and 1 are not prime
	// All negative numbers are also not prime
	public static boolean isPrime(int n) {

		if(n < 2) {
			return false;
		}

		for(int i = 2; i < n; i++) {

			if(n % i == 0) {
				return false;
			}
		}
		return true;
	}

	//With optimization
	public static boolean isPrimeOptimized(int n) {

		if(n < 2) {
			return false;
		}

		double sqrt = Math.sqrt(n);
		for(int i = 2; i <= sqrt; i++) {

			if(n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {

		LOGGER.log(INFO, "n = -10 -> result = " + isPrimeOptimized(-10));
		LOGGER.log(INFO, "n = -1 -> result = " + isPrimeOptimized(-1));
		LOGGER.log(INFO, "n = 0 -> result = " + isPrimeOptimized(0));
		LOGGER.log(INFO, "n = 1 -> result = " + isPrimeOptimized(1));
		LOGGER.log(INFO, "n = 2 -> result = " + isPrimeOptimized(2));
		LOGGER.log(INFO, "n = 3 -> result = " + isPrimeOptimized(3));
		LOGGER.log(INFO, "n = 4 -> result = " + isPrimeOptimized(4));
		LOGGER.log(INFO, "n = 5 -> result = " + isPrimeOptimized(5));
		LOGGER.log(INFO, "n = 6 -> result = " + isPrimeOptimized(6));
		LOGGER.log(INFO, "n = 7 -> result = " + isPrimeOptimized(7));
		LOGGER.log(INFO, "n = 8 -> result = " + isPrimeOptimized(8));
		LOGGER.log(INFO, "n = 9 -> result = " + isPrimeOptimized(9));
		LOGGER.log(INFO, "n = 10 -> result = " + isPrimeOptimized(10));
		LOGGER.log(INFO, "n = 11 -> result = " + isPrimeOptimized(11));
		LOGGER.log(INFO, "n = 12 -> result = " + isPrimeOptimized(12));
		LOGGER.log(INFO, "n = 13 -> result = " + isPrimeOptimized(13));
		LOGGER.log(INFO, "n = 14 -> result = " + isPrimeOptimized(14));
		LOGGER.log(INFO, "n = 15 -> result = " + isPrimeOptimized(15));
		LOGGER.log(INFO, "n = 16 -> result = " + isPrimeOptimized(16));
		LOGGER.log(INFO, "n = 17 -> result = " + isPrimeOptimized(17));

	}

}
