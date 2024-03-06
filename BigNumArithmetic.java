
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
            System.err.println("BigNumArithmetic only accepts one text file.");
            return;
        }
        else if (!args[0].endsWith(".txt")) {
            System.err.println("BigNumArithmetic only accepts a .txt file.");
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
            return;
        }

        /**
         * We must store the operators and operands in a linked stack and linked
         * list respectively. The linked lists will be made as needed in the
         * while loop.
         */
        LStack ops = new LStack();

        // Iterate through the entire file.
        while (filescan.hasNext()) {
            ops = new LStack();
            String toprint = "";
            // Make a new string array out of a line, without tabs and spaces.
            String[] linetemp = filescan.nextLine().split("[\t ]");
            // If it is empty, get the next line.
            while (linetemp.length == 0) {
                linetemp = filescan.next().split("[\t ]");
            }
            // The results of the split remove the tabs and spaces, but creates
            // blanks as a result. Count those blanks.
            Integer blankcount = 0;
            for (int i = 0; i < linetemp.length; i++) {
                if (linetemp[i].isEmpty()) {
                    blankcount++;
                }
            }
            // Make a new String array that will have only digits and operators.
            // This for loop will add those.
            String[] line = new String[linetemp.length - blankcount];
            Integer lineit = 0;
            for (int i = 0; i < linetemp.length; i++) {
                if (!linetemp[i].isEmpty()) {
                    line[lineit] = linetemp[i];
                    lineit++;
                }
            }
            // We don't need these anymore.
            linetemp = null;
            blankcount = null;
            lineit = null;
            /**
             * A for loop is needed to iterate through each
             * String for making linked lists to push into the stack.
             * It also calls the math methods to do the actual math.
             */
            for (int i = 0; i < line.length; i++) {
                LList op = new LList();
                if (line[i].equals("+")) {
                    LList int2 = (LList)ops.pop();
                    LList int1 = (LList)ops.pop();
                    LList sum = bna.add(int1, int2);
                    // After adding, make sure we are at the start of
                    // each linked list
                    int2.moveToStart();
                    int1.moveToStart();
                    sum.moveToStart();

                    for (int j = 0; j < int1.length(); j++) {
                        toprint += int1.getValue();
                        int1.next();
                    }

                    toprint += " ";

                    for (int j = 0; j < int2.length(); j++) {
                        toprint += int2.getValue();
                        int2.next();
                    }

                    toprint += " + ";
                }
                else if (line[i].equals("-")) {
                    LList int2 = (LList)ops.pop();
                    LList int1 = (LList)ops.pop();
                    LList difference = bna.subtract(int1, int2);
                    int2.moveToStart();
                    int1.moveToStart();
                    difference.moveToStart();
                    for (int j = 0; j < int1.length(); j++) {
                        toprint += int1.getValue();
                        int1.next();
                    }

                    toprint += " ";

                    for (int j = 0; j < int2.length(); j++) {
                        toprint += int2.getValue();
                        int2.next();
                    }

                    toprint += " + ";
                }
                else if (line[i].equals("*")) {
                    LList int2 = (LList)ops.pop();
                    LList int1 = (LList)ops.pop();
                    LList product = bna.multiply(int1, int2);
                    int2.moveToStart();
                    int1.moveToStart();
                    product.moveToStart();
                    for (int j = 0; j < int1.length(); j++) {
                        toprint += int1.getValue();
                        int1.next();
                    }

                    toprint += " ";

                    for (int j = 0; j < int2.length(); j++) {
                        toprint += int2.getValue();
                        int2.next();
                    }

                    toprint += " + ";
                }
                else {
                    int ind;
                    for (ind = 0; ind < line[i].length(); ind++) {
                        // equals() is needed, so wrap the character in a
                        // Character
                        // object
                        Character ch = line[i].charAt(ind);
                        if (!ch.equals('0')) {
                            break;
                        }
                    }
                    // The new string has no leading zeroes
                    String newline = line[i].substring(ind);

                    // Append each character into the linked list as an integer
                    for (int j = 0; j < newline.length(); j++) {
                        op.append(Integer.parseInt(Character.toString(newline
                            .charAt(j))));
                    }
                    ops.push(op);
                }
            }
            System.out.println(toprint);
        }

        // Close when done.
        try {
            filescan.close();
            file.close();
        }
        catch (IOException e) {
            return;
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

        int carry = 0;
        // Make sure we are at the start.
        int1.moveToStart();
        int2.moveToStart();
        // Based on subtract() and multiply().

        while (int1 != null && int1.curr.element() != null || int2 != null
            && int2.curr.element() != null || carry != 0) {
            Integer val1 = int1 != null && int1.curr != null
                ? (int)int1.curr.element()
                : 0;
            Integer val2 = int1 != null && int2.curr != null
                ? (int)int2.curr.element()
                : 0;
            Integer added = val1 + val2 + carry;
            carry = added / 10;
            added %= 10;
            Link newer = new Link(added, null);
            sum.curr = newer;

            if (int1 != null)
                int1.next();
            if (int2 != null)
                int2.next();
            if (sum.curr.next() == null) {
                sum.curr.setNext(new Link(0, null));
            }
        }
        return sum;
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
        // by calling upon the comparison helper it then compares the length so
        // that it can know what number is greater then it calls the subtracter
        // method and outputs the solution
        int comparision = comparing(int1, int1.length(), int2, int2.length());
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
    private LList subtracter(LList int1, LList int2) {
        // holds the result
        LList difference = new LList();
        LList curr = difference;
        // borrows from the last subtraction
        int transport = 0;
        while (int1 != null && int1.curr.element() != null || int2 != null
            && int2.curr.element() != null || transport != 0) {
            // gets value from int1 or 0 if int1 is null
            int val1 = int1 != null ? (int)int1.curr.element() : 0;
            // gets value from int2 or 0 if int2 is null
            int val2 = int2 != null ? (int)int2.curr.element() : 0;
            // compute the difference and stores it
            int subtracted = val1 - val2 - transport;
            // it evaluates the borrow/transport
            if (int1.length() == 1 || int2.length() == 1) {
                ;
            }
            else if (subtracted < 0) {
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
            curr.next();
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
        LList multiply = new LList();
        LList curr = multiply;
        int position = 0;

        while (int1 != null && int1.curr.element() != null) {
            // a temporary pointer for traversing the result list
            Link temp = multiply.head;
            // transports from the previous multiplication
            int transport = 0;
            // changes the position to the right for each new digit in int1
            for (int i = 0; i < position; i++) {
                temp = temp.next();
            }
            while (int2 != null && int2.curr.element() != null) {
                // multiplies
                int product = (int)int1.curr.element() * (int)int2.curr
                    .element() + transport;
                // updates the transport
                transport = product / 10;
                // update the result digit
                product %= 10;
                // this is for creating a new node if the current position in
                // the result is
                // empty
                
                if (temp.next() == null) {
                    temp.setNext(new Link(product, null));
                }
                else {
                    // or else updates the current digit in the result
                    temp.next().setElement((int)temp.next().element()
                        + product);
                }
                // moves to the new digit in the result list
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
