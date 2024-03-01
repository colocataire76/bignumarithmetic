package bignumarithmetic; // >>REMOVE THIS LINE BEFORE SUBMITTING<<

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Perform arithmetic operations for Reverse Polish Notation inputs
 */
public class BigNumArithmetic {

    /**
     * The main method. Accepts one input file.
     * 
     * @param args
     *            should be one file.
     */
    public static void main(String[] args) {
        if (args.length > 1) {
            return;
        }

        // This is a static method that requires a reference to its class.
        BigNumArithmetic bna = new BigNumArithmetic();

        // File and scanner.
        FileInputStream file = null;
        Scanner filescan = null;
        try {
            file = new FileInputStream(args[0]);
            filescan = new Scanner(file);
        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        /**
         * We must store the operators and operands in a linked stack and linked
         * list respectively. The linked lists will be made as needed in the
         * while loop.
         */
        LStack ops = new LStack();

        // Iterate through the entire file.
        while (filescan.hasNext()) {
            // Read a line in as a String array without spaces.
            String[] line = filescan.next().split(" ");

            // If it is empty, get the next line.
            if (line.length == 0) {
                line = filescan.next().split(" ");
            }

            // TODO Iterate through each string and its characters.
            for (int i = 0; i < line.length; i++) {
                for (int j = 0; j < line[i].length(); j++) {
                    LList ints = new LList();
                    if (Integer.parseInt(Character.toString(line[i].charAt(
                        j))) == 0 && Integer.parseInt(Character.toString(line[i]
                            .charAt(j++))) == 0) {
                        j++;
                    }
                    if (Integer.parseInt(Character.toString(line[i].charAt(
                        j))) >= 1) {
                        ints.append(Integer.parseInt(Character.toString(line[i]
                            .charAt(j))));
                    }
                    if (Character.toString(line[i].charAt(j)).equals("+")) {

                    }
                }
            }
        }

        // Close when done.
        try {
            filescan.close();
            file.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Adds two integers represented as linked lists and prints the output.
     * The integers are in reverse.
     * 
     * @param int1
     *            is the first operand. int2 will be added to this.
     * @param int2
     *            is the second operand. This will be added to int1.
     */
    public void add(LList int1, LList int2) {
        LList sum = new LList();
        // It is mandatory that int2's size be less than or equal to int1.
        if (int2.length() > int1.length()) {
            System.out.println("int2 must be less than or equal to int1");
            return;
        }

        // Make sure we are at the start.
        int1.moveToStart();
        int2.moveToStart();

    }


    /**
     * Subtracts two integers represented as linked lists and prints the output.
     * 
     * @param int1
     *            is the first operand. int2 will be subtracted from this.
     * @param int2
     *            is the second operand. int1 will be subtracted by this.
     */
    public void subtract(LList int1, LList int2) {
        LList difference = new LList();
    }


    /**
     * Multiplies two integers represented as linked lists and prints the
     * output.
     * 
     * @param int1
     *            is the first operand. This will be multiplied by int2.
     * @param int2
     *            is the second operand. int1 will be multiplied by this.
     */
    public void multiply(LList int1, LList int2) {
        LList product = new LList();
    }

}
