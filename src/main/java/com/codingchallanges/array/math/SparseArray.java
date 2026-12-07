package com.codingchallanges.array.math;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static java.lang.System.Logger.Level.DEBUG;

public class SparseArray {
    private static final System.Logger LOGGER = System.getLogger(SparseArray.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int totalN = Integer.parseInt(scanner.nextLine());
        final Map<String, Integer> mapWords = buildCollectionOfStrings(scanner, totalN);
        final int numberQueries = Integer.parseInt(scanner.nextLine());
        printOcurrenceOfQueries(scanner, numberQueries, mapWords);
    }

    /**
    * This method constructs a map with the collection of Strings and occurrence.
    */
    private static Map<String, Integer> buildCollectionOfStrings(Scanner scanner, int n) {
        final Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            final String line = scanner.nextLine();
            if (map.containsKey(line)) {
                map.put(line, map.get(line) + 1);
            } else {
                map.put(line, 1);
            }
        }
        return map;
    }

    private static void printOcurrenceOfQueries(Scanner scanner, int numberQueries, Map<String, Integer> mapWords) {
        for (int i = 0; i < numberQueries; i++) {
          // for each query, we look for how many times it occurs and we print on screen the value.
            final String line = scanner.nextLine();
            if (mapWords.containsKey(line)) {
                LOGGER.log(DEBUG, () -> String.valueOf(mapWords.get(line)));
            } else {
                LOGGER.log(DEBUG, () -> String.valueOf(0));
            }
        }
    }
}
