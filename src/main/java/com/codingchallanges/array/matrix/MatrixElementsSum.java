package com.codingchallanges.array.matrix;

import static java.lang.System.Logger.Level.INFO;

/**
 * matrixElementsSum
 * <p>
 * <a href="https://app.codesignal.com/arcade/intro/level-2/xskq4ZxLyqQMCLshr/solutions">matrixElementsSum</a>
 * <p>
 * After becoming famous, the CodeBots decided to move into a new building together.
 * Each of the rooms has a different cost, and some of them are free, but there's a
 * rumour that all the free rooms are haunted! Since the CodeBots are quite superstitious,
 * they refuse to stay in any of the free rooms, or any of the rooms below any of the free
 * rooms.
 * <p>
 * Given matrix, a rectangular matrix of integers, where each value represents the cost
 * of the room, your task is to return the total sum of all rooms that are suitable for
 * the CodeBots (ie: add up all the values that don't appear below a 0).
 */
public class MatrixElementsSum {
	private static final System.Logger LOGGER = System.getLogger(MatrixElementsSum.class.getName());

	//It is very easy if I just traverse column wise instead of row wise.
	private static int matrixElementsSum(int[][] matrix) {

		int rows = matrix.length;
		int cols = matrix[0].length;
		int sum = 0;

		for (int c = 0; c < cols; c++) {

			for (int r = 0; r < rows; r++) {

				int cost = matrix[r][c];
				if (cost > 0) {
					sum += cost;
				} else  {
					break;
				}
			}
		}

		return sum;
	}

	public static void main(String[] args) {

//		index layout of a 3 x 3 matrix
//		 {
//				{00, 01, 02, 03},
//				{10, 11, 12, 13},
//				{20, 21, 22, 23},
//				{30, 31, 32, 33}
//		}

		int[][] matrix_1 = {
				{0, 1, 1, 2},
				{0, 5, 0, 0},
				{2, 0, 3, 3}
		};
//		Expected Output: 1 + 5 + 1 + 2 = 9
		LOGGER.log(INFO, String.valueOf(matrixElementsSum(matrix_1)));

		int[][] matrix_2 = {
				{1, 1, 1, 0},
				{0, 5, 0, 1},
				{2, 1, 3, 10}
		};
		//Expected Output: 1 + 1 + 1 + 5 + 1 = 9
		LOGGER.log(INFO, String.valueOf(matrixElementsSum(matrix_2)));
	}

}
