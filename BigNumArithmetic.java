package bignumarithmetic;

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
            System.err.println();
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
            // This is done with a nested for loop. The outer loop is for the
            // String array's length and operators.
            LList op = new LList();
            for (int i = 0; i < line.length; i++) {
                if (line[i].equals("+")) {
                    bna.add((LList)ops.pop(), (LList)ops.pop());
                }
                else if (line[i].equals("-")) {
                    bna.subtract((LList)ops.pop(), (LList)ops.pop());
                }
                else if (line[i].equals("*")) {
                    bna.multiply((LList)ops.pop(), (LList)ops.pop());
                }
                // The inner loop is for each number.
                // Remove leading zeroes
                int ind;
                for (ind = 0; ind < line[i].length(); ind++) {
                    // equals() is needed, so wrap the character in a Character object
                    Character ch = line[i].charAt(ind);
                    if (!ch.equals('0')) {
                        break;
                    }
                }
                // The new string has no leading zeroes 
                String newline = line[i].substring(ind);
                
                // Append each character into the linked list as an integer
                for (int j = 0; j < newline.length(); j++) {
                    op.append(Integer.parseInt(Character.toString(newline.charAt(j))));
                }
                ops.push(op);
                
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
     * @return
     */
    public LList add(LList int1, LList int2) {
        LList sum = new LList();
        LList curr = sum;

        int carry = 0;
        // Make sure we are at the start.
        int1.moveToStart();
        int2.moveToStart();
        while (int1 != null || int2 != null || carry != 0) {
            int val1 = int1 != null && int1.curr != null
                ? (int)int1.curr.element()
                : 0;
            int val2 = int1 != null && int2.curr != null
                ? (int)int2.curr.element()
                : 0;
            int added = val1 + val2 + carry;
            carry = added / 10;
            added %= 10;
            curr.curr.setElement(added);

            if (int1 != null)
                int1.curr = int1.curr.next();
            if (int2 != null)
                int2.curr = int2.curr.next();
            if (curr.curr.next() == null) {
                curr.curr.setNext(new Link(0, null));
            }
            curr.curr = curr.curr.next();
        }
        return sum;
    }


    private int getlength(LList list) {
        int length = 0;
        while (list != null && list.curr != null) {
            length++;
            list.curr = list.curr.next();

        }
        return length;
    }


    /**
     * Subtracts two integers represented as linked lists and prints the output.
     *
     * @param int1
     *            is the first operand. int2 will be subtracted from this.
     * @param int2
     *            is the second operand. int1 will be subtracted by this.
     * @return
     */

// subtraction method
    public LList subtract(LList int1, LList int2) {
        // fetches the length of int 1 && int2
        int size1 = getlength(int1);
        int size2 = getlength(int2);
        // by calling upon the comparision helper it then compares the length so
        // that it can know what number is greater then it calls the subtracter
        // method and outputs the solution
        int comparision = comparing(int1, size1, int2, size2);
        // if int2 is greater or equals to int1
        if (comparision >= 0) {
            return subtracter(int1, int2);

        }
        else {
            // if int2 is greater than int1 then add a negative sign to the
            // solution
            LList solution = subtracter(int2, int1);
            solution.curr.setElement(-1 * (int)solution.curr.element());
            return solution;
        }

    }


    // a subtraction helper
    public LList subtracter(LList int1, LList int2) {
        // holds the result
        LList difference = new LList();
        LList curr = difference;
        // borrows from the last subtraction
        int transport = 0;
        while (int1 != null || int2 != null || transport != 0) {
            // gets value from int1 or 0 if int1 is null
            int val1 = int1 != null ? (int)int1.curr.element() : 0;
            // gets value from int2 or 0 if int2 is null
            int val2 = int2 != null ? (int)int2.curr.element() : 0;
            // compute the difference and stores it
            int subtracted = val1 - val2 - transport;
            // it evaluates the borrow/transport
            if (subtracted < 0) {
                subtracted += 10;
                transport = 1;
            }
            else {
                transport = 0;
            }
            // adding the subtracted value to the result list
            curr.curr.setElement(subtracted);
            // moves to the next digits in int1 and int2
            if (int1 != null)
                int1.curr = int1.curr.next();
            if (int2 != null)
                int2.curr = int2.curr.next();
            // moving to the next number in the result list
            if (curr.curr.next() == null) {
                // creating a node if the next up node is null
                curr.curr.setNext(new Link(0, null));
            }
            curr.curr = curr.curr.next();
        }
        // returns the difference
        return difference;

    }


    // a helper function that compares two numbers int1 && int2
    private int comparing(LList num1, int length1, LList num2, int length2) {
        if (length1 > length2) {
            return 1;
        }
        else if (length1 < length2) {
            return -1;

        }
        else {
            while (num1 != null && num2 != null && num1.curr != null
                && num2.curr != null) {
                int number1 = (int)num1.curr.element();
                int number2 = (int)num2.curr.element();
                if (number1 > number2) {
                    return 1;
                }
                else if (number1 < number2) {
                    return 0;
                }
                num1.curr = num1.curr.next();
                num2.curr = num2.curr.next();

            }
            return -1;

        }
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
    // a function that compute multiplication and returns value
    public LList multiply(LList int1, LList int2) {
        // a node/place to hold the result
        LList multiply = new LList(0);
        LList curr = multiply;
        int position = 0;

        while (int1 != null) {
            // a temporary pointer for traversing the result list
            Link temp = multiply.head;
            // transports from the previous multiplication
            int transport = 0;
            // changes the position to the right for each new digit in int1
            for (int i = 0; i < position; i++) {
                temp = temp.next();
            }
            while (int2 != null) {
                // multiplies
                int product = (int)int1.curr.element() * (int)int2.curr
                    .element() + transport;
                // updates the transport
                transport = product / 10;
                // update the result digit
                product %= 10;
                // this is for creating a new node if the current position in the result is
                // empty
                if (temp.next() == null) {
                    temp.setNext(new Link(product, null));
                }
                else {
                    // or else updates the current digit in the result
                    temp.next().setElement((int)temp.next().element()
                        + product);
                }
                // moves to the neew digit in the result list
                temp = temp.next();
                int2.next();

            }
            // updates the result for next digit in int1
            if (transport > 0) {
                temp.setNext(new Link(transport, null));

            }
            // moves to the next digit in int1
            int1.curr = int1.curr.next();
            // resets int2 to the beginning of int2
            int2.curr = multiply.head;
            // updates;
            position++;

        }
        // returns the result
        return multiply;
    }

}
