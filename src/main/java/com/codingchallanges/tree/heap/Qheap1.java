package com.codingchallanges.tree.heap;

import java.util.PriorityQueue;
import java.util.Scanner;

import static java.lang.System.Logger.Level.DEBUG;

// Facebook
public class Qheap1 {
    private static final System.Logger LOGGER = System.getLogger(Qheap1.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine());

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        while (q > 0) {
            String[] line = scanner.nextLine().split(" ");
            performOp(line, queue);
            q--;
        }
    }

    private static void performOp(String [] line, PriorityQueue<Integer> pq) {
        switch(Integer.parseInt(line[0])) {
            case 1:
                pq.add(Integer.parseInt(line[1]));
                break;
            case 2:
                pq.remove(Integer.parseInt(line[1]));
                break;
            case 3:
                LOGGER.log(DEBUG, () -> String.valueOf(pq.peek()));
        }
    }
}
