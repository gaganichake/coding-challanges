package com.codingchallanges.recursion.sequence;

import java.util.Scanner;

import static java.lang.System.Logger.Level.INFO;
import static java.lang.System.Logger.Level.DEBUG;

public class Print1toNRecursively {
    private static final System.Logger LOGGER = System.getLogger(Print1toNRecursively.class.getName());

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LOGGER.log(INFO, "Enter 0 to exit.");
        while(true) {
            int n = in.nextInt();
            if (n == 0) break;
            printRecursively(n);
        }
    }

    private static void printRecursively(int n) {
        if (n > 0) {
            printRecursively(n - 1);
            LOGGER.log(DEBUG, () -> String.valueOf(n));
        }
    }
}
