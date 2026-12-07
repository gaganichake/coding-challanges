package com.codingchallanges.array.matrix;

import static java.lang.System.Logger.Level.INFO;

/** 
 * <a href="https://www.codewars.com/kata/5a3f1c0e8f27f2d9b00000b4/train/java">analyze_brick</a>
 * <p>
 * Time complexity: O(n)
 * Space complexity: O(1)
 * where n is the number of bricks in the wall
 *
 * @author Ashish Kumar
 * @since 30th Dec, 2024
 * <p>
 * Dec, 2024 - Paypal
 * Given a wall and a position, write a function to return how many neighbors the brick at that position has.
 * <p>
 * The position within the wall is given from the top-left. This position may fall anywhere within a brick
 * (not necessarily at the start) and identifies the brick where it points to. Additionally, depending on
 * the brick width, there can be multiple positions to identify the same brick.
 * <p>
 * For example, in the wall below (positions are noted by dots • in the schema below):
 * - the brick at (0, 2) has four neighbors.
 * - the brick at (2, 5) has seven neighbors.
 * - the brick at (4, 2) has six neighbors.
 * - the brick at (5, 6) has three neighbors.
 * - the brick at (5, 7) has two neighbors.
 * <p>
 *     +---+---+---+---+---+---+---+---+---+
 *     |         •  (7)            | 1 | 1 |
 *     +---+---+---+---+---+---+---+---+---+
 *     |         5         | 1 | 1 |   2   |
 *     +---+---+---+---+---+---+---+---+---+
 *     |     3     |      (4)•     | 1 | 1 |
 *     +---+---+---+---+---+---+---+---+---+
 *     | 1 | 1 | 1 | 1 |     3     |   2   |
 *     +---+---+---+---+---+---+---+---+---+
 *     | 1 |  (2)• | 1 |     3     |   2   |
 *     +---+---+---+---+---+---+---+---+---+
 *     | 1 | 1 | 1 | 1 |    (3)  • | •(2)  |
 *     +---+---+---+---+---+---+---+---+---+
 * <p>
 * brick_wall_7 = [
 * [7,1,1],
 * [5,1,1,2],
 * [3,4,1,1], col = j (2, 5)-->  i=2, j=0 -> j++, col + 3 -> (i=2, j=1), col=3, (2, 1), col=7 {{(2, 5) -> (2, 1)}}
 * [1,1,1,1,3,2],
 *  [1,2,1,3,2],
 *  [1,1,1,1,3,2]
 * ]
 * <p>
 * brick_wall_8 = [
 * [1,1,1,1,1,1,1,1],
 * [1,1,1,1,1,1,1,1],
 * [1,1,1,1,1,1,1,1]
 * ]
 * <p>
 * brick_wall_9 = [
 * [1,5,1]
 * ]
 * <p>
 * brick_wall_10 = [
 *  [3],
 *  [3]
 * ]
 * <p>
 * analyze_brick(brick_wall_7, 0, 2) => 4
 * analyze_brick(brick_wall_7, 2, 5) => 7
 * analyze_brick(brick_wall_7, 4, 2) => 6
 * analyze_brick(brick_wall_7, 5, 6) => 3
 * analyze_brick(brick_wall_7, 5, 7) => 2
 * analyze_brick(brick_wall_8, 1, 1) => 4
 * analyze_brick(brick_wall_9, 0, 4) => 2
 * analyze_brick(brick_wall_10, 0, 2)=> 1
 * <p>
 * Complexity analysis variables:
 * <p>
 * n: number of bricks in the wall
 * w: wall width
 * h: wall height (in layers)
 * */

public class Wall {
        private static final System.Logger LOGGER = System.getLogger(Wall.class.getName());

        public static void main(String[] argv) {
            int[][] brick_wall_7 = {
                    {7, 1, 1},
                    {5, 1, 1, 2},
                    {3, 4, 1, 1},
                    {1, 1, 1, 1, 3, 2},
                    {1, 2, 1, 3, 2},
                    {1, 1, 1, 1, 3, 2}
            };

            int[][] brick_wall_8 = {
                    {1, 1, 1, 1, 1, 1, 1, 1},
                    {1, 1, 1, 1, 1, 1, 1, 1},
                    {1, 1, 1, 1, 1, 1, 1, 1}
            };

            int[][] brick_wall_9 = {
                    {1, 5, 1}
            };

            int[][] brick_wall_10 = {
                    {3},
                    {3}
            };

            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_7, 0, 2)));
            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_7, 2, 5)));
            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_7, 4, 2)));
            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_7, 5, 6)));
            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_7, 5, 7)));
            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_8, 1, 1)));
            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_9, 0, 4)));
            LOGGER.log(INFO, String.valueOf(analyze_brick(brick_wall_10, 0, 2)));

        }

    private static int analyze_brick(int[][] wall, int i, int j){
        int width = wall[0].length;
        int height = wall.length;

        // Check if the position is valid
        if (i < 0 || i >= height || j < 0 || j >= width) {
            return 0; // Invalid position
        }

        int brickValue = wall[i][j];
        int neighbors = 0;

        // Check all four directions (up, down, left, right)
        if (i > 0 && wall[i - 1][j] == brickValue) neighbors++; // Up
        if (i < height - 1 && wall[i + 1][j] == brickValue) neighbors++; // Down
        if (j > 0 && wall[i][j - 1] == brickValue) neighbors++; // Left
        if (j < width - 1 && wall[i][j + 1] == brickValue) neighbors++; // Right

        return neighbors;
    }

        //TODO - Incomplete
//        private static int analyze_brick(int[][] wall, int i, int j){
//
//            int width = Arrays.stream(wall[0]).sum();
//
//            System.out.println("width = " + width + ", height = " + wall.length);
//
//            return 0;
//        }

}
