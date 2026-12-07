package com.codingchallanges.array.string;

import java.util.HashSet;
import java.util.Set;

import static java.lang.System.Logger.Level.INFO;

public class RemoveDuplicates {
	private static final System.Logger LOGGER = System.getLogger(RemoveDuplicates.class.getName());

	public static String removeDuplicates(String s) {

		StringBuilder sb = new StringBuilder(s);

		Set<Character> set = new HashSet<>();

		for(int i = 0; i < sb.length(); i++) {

			if(set.contains(sb.charAt(i))) {

				sb.deleteCharAt(i--);

			} else {

				set.add(sb.charAt(i));
			}

		}

		return sb.toString();
	}

	public static void main(String[] args) {

		LOGGER.log(INFO, String.valueOf(removeDuplicates("ABCDEEFGHAIJCDKLMNOGPQRSTUVVUWXYZ")));

	}

}
