package com.codingchallanges.array.math;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;

/**
 * Facebook Coding interview
 * May 29, 2024
 * <p>
 * Problem 2
 * <p>
 * [[“NY” : “8”],
 * [“CF” : “5”],
 * [“SF” : “7”]]
 * <p>
 * 8/20 = 40%
 * 5/20 = 25%
 * 7/20 =  35%
 * <p>
 * Where 20 is the sum of all weightage 8 +  5 + 7 = 20
 * Implements the function to return the city name, randomly, based on the weightage provided in the table.
 * How you would you avoid the space complexity if the table is provided as an input?
 * <p>
 * String getRandomCity(String[][] cityTable){
 * <p>
 * return "city code"
 * }
 */

public class RandomCity {
    private static final System.Logger LOGGER = System.getLogger(RandomCity.class.getName());

    public static void main(String[] args) {

        String[][] cityTable = new String[][]{{"NY", "8"}, {"CH", "5"},{"SF", "7"}};

//        System.out.println("City code = " + getRandomCity(cityTable));
        LOGGER.log(INFO, "City code = " + getRandomCityWithoutUsingMap(cityTable));
    }

    private static String getRandomCity(String[][] cityTable){

        Map<Integer, String> map = new TreeMap<>();

        int totalWeightage = 0;

        for(String[] pair : cityTable) {

            totalWeightage += Integer.valueOf(pair[1]);

            map.put(totalWeightage, pair[0]);
        }

        LOGGER.log(DEBUG, () -> String.valueOf(map));
        LOGGER.log(DEBUG, "totalWeightage = " + totalWeightage);

        int randomNumber = (int)(Math.random() * totalWeightage+1);
        LOGGER.log(DEBUG, () -> "randomNumber = " + randomNumber);
        int prevAccumulatedWeightage = 0;

        for(Integer accumulatedWeightage : map.keySet()) {

            if(randomNumber > prevAccumulatedWeightage && randomNumber <= accumulatedWeightage) {
                return map.get(accumulatedWeightage);
            }
            prevAccumulatedWeightage = accumulatedWeightage;
        }
        return "";
    }

    // Avoid use of Map to reduce space complexity
    private static String getRandomCityWithoutUsingMap(String[][] cityTable){

        int totalWeightage = Arrays.stream(cityTable).mapToInt(l -> Integer.parseInt(l[1])).sum();
        LOGGER.log(DEBUG, () -> "totalWeightage = " + totalWeightage);

        int randomNumber = (int)(Math.random() * totalWeightage+1);
        LOGGER.log(DEBUG, () -> "randomNumber = " + randomNumber);

        int accumulatedWeightage = 0;

        for(String[] city : cityTable) {

            int cityWeightage = Integer.valueOf(city[1]);
            int nextAccumulatedWeightage = accumulatedWeightage + cityWeightage;

            if(randomNumber > accumulatedWeightage && randomNumber <= nextAccumulatedWeightage) {
                return city[0];
            }
            accumulatedWeightage = nextAccumulatedWeightage;
        }

        return "";
    }
}
