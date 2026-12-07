package com.codingchallanges.array.math;

import static java.lang.System.Logger.Level.INFO;

/**
 * Calculate x to the power of n
 */
public class Pow {
	private static final System.Logger LOGGER = System.getLogger(Pow.class.getName());

	// Iterative O(n)
	public static double pow(double x, int n) {

		double product = 1.0;

		for (int i = 0; i < Math.abs(n); i++) {
			product = product * x;
		}

		if (n < 0)
			return 1 / product;
		else
			return product;
	}


    // Using recursion O(n)
    static double powRec(double x, int n) {

    	if(n == 0) return 1.0;

    	if(n > 0)
    		return x * powRec(x, n-1);
    	else
    		return 1/x * powRec(x, n+1);
    }

    // Dynamic programming O(n/2)
    public static double fastPow(double x, int n) {

        if (n == 0) {
            return 1.0;
        }

        if (n < 0) {
            x = 1 / x;
            n = -n;
        }

        double half = fastPow(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }

    }

	public static void main(String[] args) {

		LOGGER.log(INFO, String.valueOf(pow(5, 3)));
		LOGGER.log(INFO, String.valueOf(pow(2, -4)));

		LOGGER.log(INFO, String.valueOf(powRec(5, 3)));
		LOGGER.log(INFO, String.valueOf(powRec(2, -4)));

		LOGGER.log(INFO, String.valueOf(fastPow(5, 3)));
		LOGGER.log(INFO, String.valueOf(fastPow(2, -4)));
	}
}
