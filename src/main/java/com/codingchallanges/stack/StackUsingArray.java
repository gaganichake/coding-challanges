package com.codingchallanges.stack;

import static java.lang.System.Logger.Level.INFO;

public class StackUsingArray {
	private static final System.Logger LOGGER = System.getLogger(StackUsingArray.class.getName());

	private final int[] array = new int[5];
	
	private int topIndex; // remove things from here
	
	public StackUsingArray() {
		topIndex = array.length;
	}

	public boolean isEmpty() {

		return topIndex == array.length;
	}

	public int peek() {

		if (isEmpty())
			throw new IllegalStateException("This stack is empty!");

		return array[topIndex];
	}

	public void push(int val) {
		
		if(topIndex > 0) {
			topIndex--;
			array[topIndex] = val;
		} else {
			throw new IllegalStateException("Stack overflow!");
		}
		
	}

	public int pop() {
		
		if (isEmpty())
			throw new IllegalStateException("This stack is empty!");
		
		int val = array[topIndex];
		topIndex++;

		return val;

	}
	
	public static void main(String[] args) {
		
		StackUsingArray stack = new StackUsingArray();
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		LOGGER.log(INFO, String.valueOf(stack.pop()));

		LOGGER.log(INFO, String.valueOf(stack.peek()));
		
		stack.push(1);
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));
		
		stack.push(2);
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		LOGGER.log(INFO, String.valueOf(stack.pop()));
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));
		
		stack.push(2);
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));
		
		stack.push(3);
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		stack.push(4);
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));
		
		stack.push(5);
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));
		
		stack.push(6);
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		LOGGER.log(INFO, String.valueOf(stack.pop()));
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		LOGGER.log(INFO, String.valueOf(stack.pop()));
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		LOGGER.log(INFO, String.valueOf(stack.pop()));
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		LOGGER.log(INFO, String.valueOf(stack.pop()));
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));

		LOGGER.log(INFO, String.valueOf(stack.pop()));
		
		LOGGER.log(INFO, String.valueOf(stack.peek()));
		
	}

}
