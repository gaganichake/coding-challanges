package com.codingchallanges.prefixsum;

import java.util.Arrays;
import java.util.HashMap;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;

/**
 * <a href="https://leetcode.com/problems/subarray-sum-equals-k/">subarray-sum-equals-k</a>
 * <p>
 * Given an array of integers and an integer k, you need to
 * find the total number of continuous sub-arrays whose sum
 * equals to k.
 * <p>
 * Also see TwoSumSingleArray
 */
public class SubarraySum {
	private static final System.Logger LOGGER = System.getLogger(SubarraySum.class.getName());

	/*
	 * Brute force approach
	 * Time complexity: O(n * n)
	 * Space complexity: O(1)
	 */
    public static int subarraySum(int[] nums, int k) {

        int total = 0;
        int sum;

        for(int i = 0; i < nums.length; i++){

            sum = 0;

            for(int j = i; j < nums.length; j++){

                sum+=nums[j];

             	//Do not break here as negative value can also produce same result
                // Like[1, -1, 0] for k = 0
                if(sum == k){
                    total++;
                }
            }
        }
        return total;
    }

	/*
	 * Best performance
	 * Time complexity: O(n)
	 * Space complexity: O(n)
	 */
    public static int subarraySum2(int[] nums, int k) {

        int count = 0, sum = 0;
        HashMap <Integer, Integer > map = new HashMap<>();// sum -> Count

        map.put(0, 1);

        for (int num : nums) {

            sum += num;

            count += map.getOrDefault(sum - k, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        LOGGER.log(DEBUG, () -> "map = " + map);
        return count;
    }

	/*
	 * Prefix sum with array-based counter approach
	 * Time complexity: O(n)
	 * Space complexity: O(n)
	 */
    public static int subarraySum3(int[] nums, int k) {

        int count = 0;
        int[] prefixSum = new int[nums.length + 1];
        HashMap<Integer, Integer> counter = new HashMap<>(); // prefix sum -> count

        counter.put(0, 1); // Base case: empty prefix

	    for(int i = 0; i < nums.length; i++){

	    	prefixSum[i+1] = prefixSum[i] + nums[i];

	    	// Check if (currentPrefixSum - k) exists in counter
	    	int target = prefixSum[i+1] - k;
	    	count += counter.getOrDefault(target, 0);

	    	// Add current prefix sum to counter
	    	counter.put(prefixSum[i+1], counter.getOrDefault(prefixSum[i+1], 0) + 1);
		}
        LOGGER.log(DEBUG, () -> "prefixSum = " + Arrays.toString(prefixSum));


        return count;
    }

	public static void main(String[] args) {

//		int[] nums = {1, 1, 1};
//		int k = 2;

// 		int[] nums = {1, 2, 3};
//		int k = 3;

        int[] nums = {1, 2, 1, 2, 1};
        int k = 3;

//		int[] nums = {28,54,7,-70,22,65,-6};
//		int k = 100;

//		int[] nums = {0,0,0,0,0,0,0,0,0,0};
//		int k = 0;

		LOGGER.log(INFO, "count = " + subarraySum(nums, k));
		LOGGER.log(INFO, "count = " + subarraySum2(nums, k));
		LOGGER.log(INFO, "count = " + subarraySum3(nums, k));
	}

}
