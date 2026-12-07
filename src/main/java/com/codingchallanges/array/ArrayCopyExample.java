package com.codingchallanges.array;

import java.util.*;

import static java.lang.System.Logger.Level.DEBUG;

public class ArrayCopyExample {
 private static final System.Logger LOGGER = System.getLogger(ArrayCopyExample.class.getName());

/**
 * Examples of array conversions to different data sets
 * 1. Clone an array int[] array = myArray.clone();
 * 2. Copy of array, it will return a new sub-array based on desired size. All positions start from 0. int[] newArray = Arrays.copyOf(originalArray, newLength);
 * 3. Copy one array to another array: System.arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
 * 4. Create a copy of existing ArrayList: new ArrayList<String>(myList)
 * 5. Assigns a default value to each element of the array: Arrays.fill(myArray, -1);
 * <p>
 * <a href="https://www.hackerrank.com/challenges/quicksort2/problem">quicksort2</a>
 */

    public static void main(String[] arg) {

        cloneArray();

        copyOfArray();

        copyRangeOfArray();

        copyOfArrayList();

        assingDefaultValueToArray();

        swapValuesOfArrayList();

        alphabateIndex();

        heapTest(new PriorityQueue<>()); // default is Min heap

        heapTest(new PriorityQueue<>(Comparator.reverseOrder())); // Max heap

        charToString();

    }

    private static void charToString() {
        char[] chars = {'a', 'b', 'c'};

        LOGGER.log(DEBUG, () -> String.valueOf(new String(chars)));
        LOGGER.log(DEBUG, () -> String.valueOf(String.valueOf(chars)));
    }

    private static void heapTest(PriorityQueue<Integer> heap) {
        heap.add(100);
        heap.add(1);
        heap.add(50);

        LOGGER.log(DEBUG, () -> String.valueOf(heap.peek()));
    }

    private static void alphabateIndex() {
        LOGGER.log(DEBUG, () -> "'b' - 'a' = " + ('b' - 'a'));
        LOGGER.log(DEBUG, () -> "'z' - 'a' = " + ('z' - 'a'));
        LOGGER.log(DEBUG, () -> "'B' - 'A' = " + ('B' - 'A'));
        LOGGER.log(DEBUG, () -> "'Z' - 'A' = " + ('Z' - 'A'));
        LOGGER.log(DEBUG, () -> "'a' - 'A' = " + ('a' - 'A'));
        LOGGER.log(DEBUG, () -> "'z' - 'Z' = " + ('z' - 'Z'));
        LOGGER.log(DEBUG, () -> "'a' - 'Z' = " + ('a' - 'Z'));
        LOGGER.log(DEBUG, () -> String.valueOf((char)('Z'+1) + ", " + (char)('Z'+2) + ", " + (char)('Z'+3)
                + ", " + (char)('Z'+4) + ", " + (char)('Z'+5) + ", " + (char)('Z'+6)
                + ", " + (char)('Z'+7) + ", " + (char)('Z'+8)));
    }

    private static void swapValuesOfArrayList() {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);

        Collections.swap(list, 0, 1);
        LOGGER.log(DEBUG, () -> "7. Swaps the elements at the specified positions in a Array list: Collections.swap(list, i, j): " + list);
    }

    private static void assingDefaultValueToArray() {
        int[] array = new int[10];

        Arrays.fill(array, -1);

        LOGGER.log(DEBUG, () -> "5. Assigns a default value to each element of the array: " + Arrays.toString(array));
    }

    private static void copyOfArrayList() {
        List<Integer> originalArrayList = new ArrayList<>();
        originalArrayList.add(1);
        originalArrayList.add(2);

        List<Integer> arrayList = new ArrayList<>(originalArrayList);

        LOGGER.log(DEBUG, () -> "4. Create a copy of ArrayList: " + arrayList);
    }

    private static void copyRangeOfArray() {
        int[] myArray = {5, 6, 7};

        int[] array = new int[2];

        System.arraycopy(myArray, 1, array, 0, 2);

        LOGGER.log(DEBUG, () -> "3. Copy one array to another array: " + Arrays.toString(array));
    }

    private static void copyOfArray() {

        int[] myArray = {5, 6, 7};

        int[] array = Arrays.copyOf(myArray, 2);

        LOGGER.log(DEBUG, () -> "2. Copy of array, it will return a new sub-array based on desired size. All positions start from 0: " + Arrays.toString(array));
    }

    private static void cloneArray() {
        int[] myArray = {5, 6, 7};

        int[] array = myArray.clone();

        LOGGER.log(DEBUG, () -> "1. Clone an array int[]: " + Arrays.toString(array));
    }

}
