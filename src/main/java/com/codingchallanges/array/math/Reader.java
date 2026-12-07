package com.codingchallanges.array.math;

import static java.lang.System.Logger.Level.INFO;

/**
 * <a href="https://leetcode.com/problems/read-n-characters-given-read4/">read-n-characters-given-read4</a>
 * <p>
 * The read4 API is defined in the parent class Reader4.
 *     int read4(char[] buf4);
 */
public class Reader extends Reader4{
	private static final System.Logger LOGGER = System.getLogger(Reader.class.getName());

	/**
     * @param buf Destination buffer
     * @param n   Number of characters to read
     * @return    The number of actual characters read
     */
    public int read(char[] buf, int n) {

        int totalRead = 0;
        int readSize = 4;
        char[] buf4 = new char[4];// temporary buffer

        while(totalRead < n && readSize == 4){

        	readSize = read4(buf4);

            for(int i = 0; i < readSize; i++){

                buf[totalRead++] = buf4[i];

                if(totalRead == n)
                    return totalRead;
            }
        }
        return totalRead;
    }

	public static void main(String[] args) {

		Reader reader = new Reader();
		LOGGER.log(INFO, String.valueOf(reader.read(new char[999999], 0)));
		LOGGER.log(INFO, String.valueOf(reader.read(new char[999999], 4)));
		LOGGER.log(INFO, String.valueOf(reader.read(new char[999999], 5)));
		LOGGER.log(INFO, String.valueOf(reader.read(new char[999999], 25)));

	}

}
