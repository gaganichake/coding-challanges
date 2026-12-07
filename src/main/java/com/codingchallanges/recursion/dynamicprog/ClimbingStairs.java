package com.codingchallanges.recursion.dynamicprog;

import java.util.HashMap;
import java.util.Map;

import static java.lang.System.Logger.Level.INFO;

/**
 * climbingStairs
 * <p>
 * <a href="https://leetcode.com/problems/climbing-stairs/">climbingStairs</a>
 * You are climbing a staircase. It takes n steps to reach the top.
 * <p>
 * Each time you can either climb 1 or 2 or 3
 * In how many distinct ways can you climb to the top?
 * <p>
 * Example
 * For n = 1, the output should be solution(n) = 1;
 * <p>
 * For n = 2, the output should be solution(n) = 2.
 * You can either climb 2 steps at once or climb 1 step two times.
 * <p>
 * CTCI 9.1
 */
public class ClimbingStairs {
	private static final System.Logger LOGGER = System.getLogger(ClimbingStairs.class.getName());

	private static final Map<Integer, Integer> map = new HashMap<>();

	public static int climbingStairsWithMap(int n) {

		if(n < 0) return 0;// Crossing the final step, invalid step.

		// n == 0 means you have reached to the top.
		if(n == 0) return 1; // Reaching to top counts for one distinct way

		// You can choose a combination on 1, 2 and/or 3 steps while climbing
		map.put(n, climbingStairsWithMap(n - 1)
					+ climbingStairsWithMap(n - 2)
					+ climbingStairsWithMap(n - 3));

		return map.get(n);
	}

	private static int climbingStairs(int n) {

		if(n == 0) return 1; // Reached to the top at final step

		if(n < 0) return 0; // Crossing the final step, invalid step.

		return climbingStairs(n-1) + climbingStairs(n-2) + climbingStairs(n-3);
	}

	public static void main(String[] args) {

		LOGGER.log(INFO, String.valueOf(climbingStairsWithMap(1)));
		LOGGER.log(INFO, String.valueOf(climbingStairsWithMap(2)));
		LOGGER.log(INFO, String.valueOf(climbingStairsWithMap(3)));
		LOGGER.log(INFO, String.valueOf(climbingStairsWithMap(4)));
		LOGGER.log(INFO, String.valueOf(climbingStairsWithMap(5)));
		LOGGER.log(INFO, String.valueOf(map));

	}

}
