package com.codingchallanges.array.math;

import static java.lang.System.Logger.Level.DEBUG;

public class Reader4 {
	private static final System.Logger LOGGER = System.getLogger(Reader4.class.getName());

	private static int totalRead = 0;

	public int read4(char[] buf4){

		String file = "abcdefghijklmnopqrstuvwzyz";
		int thisRead = 4;

		if((file.length()-totalRead) > 4) {
			totalRead+=thisRead;
		} else {
			thisRead = file.length()-totalRead;
			totalRead+=thisRead;
		}

		LOGGER.log(DEBUG, () -> "totalRead="+totalRead);
		return thisRead;
	}
}
