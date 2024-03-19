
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
        else if (!args[0].endsWith(".txt")) {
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
            LList temp = null;
            ops = new LStack();
            String toprint = "";
            String result = "";
            // Make a new string array out of a line, without tabs and spaces.
            String linet = filescan.nextLine();

            // If it is empty, get the next line.
            while (linet.equals("")) {
                linet = filescan.nextLine();
            }
            String[] linetemp = linet.split("[\t ]");
            // The results of the split remove the tabs and spaces, but creates
            // blanks as a result. Count those blanks.
            int blankcount = 0;
            for (int i = 0; i < linetemp.length; i++) {
                if (linetemp[i].isEmpty()) {
                    blankcount++;
                }
            }
            // Make a new String array that will have only digits and operators.

            String[] line = new String[linetemp.length - blankcount];

            int lineit = 0;
            // This for loop will add those.
            for (int i = 0; i < linetemp.length; i++) {
                if (!linetemp[i].isEmpty()) {
                    line[lineit] = linetemp[i];
                    lineit++;
                }
            }

            // Echo what was inputed
            for (int i = 0; i < line.length; i++) {
                toprint += line[i] + " ";
            }

            // If even, the result is nothing. Skip the expression.
            if (line.length % 2 == 0) {
                System.out.println(toprint + "=");
                continue;
            }
            // We don't need these anymore.
            linetemp = null;
            linet = null;
            System.gc();
            /**
             * A for loop is needed to iterate through each
             * String for making linked lists to push into the stack.
             * It also calls the math methods to do the actual math.
             */
            LList int2 = null;
            LList int1 = null;
            int addcount = 0;
            int subcount = 0;
            int mulcount = 0;
            for (int i = 0; i < line.length; i++) {
                LList op = new LList();
                if (line[i].equals("+")) {
                    if (addcount >= 1) {
                        int2 = new LList();
                        for (int j = 0; j < result.length(); j++) {
                            int2.insert((int)Integer.parseInt(Character
                                .toString(result.charAt(j))));
                        }
                    }
                    else
                        int2 = (LList)ops.pop();
                    int2.moveToStart();
                    int1 = (LList)ops.pop();
                    int1.moveToStart();
                    LList sum;
                    if (bna.comparing(int1, int1.length(), int2, 
                        int2.length()) >= 0)
                        sum = bna.add(int1, int2);
                    else
                        sum = bna.add(int2, int1);
                    temp = sum;
                    // After adding, make sure we are at the end of
                    // each linked list
                    int2.moveToStart();
                    int1.moveToStart();
                    sum.moveToStart();

                    // One of these could have been zero.
                    // If so, move it to the end.
                    if (int1 == sum || int2 == sum) {
                        sum.moveToEnd();
                        sum.prev();
                        for (int j = 0; j < sum.length(); j++) {
                            result = sum.curr.element() + result;
                            sum.next();
                        }
                    }
                    else if (addcount >= 1) {
                        // If we have added before, change the result to fit.
                        result = "";
                        for (int j = 0; j < sum.length(); j++) {
                            result += sum.curr.element();
                            sum.next();
                        }
                    }
                    else {
                        for (int j = 0; j < sum.length(); j++) {
                            result += sum.curr.element();
                            sum.next();
                        }
                    }
                    sum.moveToStart();
                    temp.moveToStart();
                    addcount++;
                }
                else if (line[i].equals("-")) {
                    if (subcount >= 1) {
                        int2 = new LList();
                        for (int j = 0; j < result.length(); j++) {
                            int2.insert((int)Integer.parseInt(Character
                                .toString(result.charAt(j))));
                        }
                    }
                    else
                        int2 = (LList)ops.pop();
                    int1 = (LList)ops.pop();
                    int2.moveToStart();
                    int1.moveToStart();
                    LList difference = bna.subtract(int1, int2);
                    temp = difference;
                    // After adding, make sure we are at the end of
                    // each linked list
                    int2.moveToStart();
                    int1.moveToStart();
                    difference.moveToStart();
                    
                 // One of these could have been zero.
                    // If so, move it to the end.
                    if (int1 == difference || int2 == difference) {
                        difference.moveToEnd();
                        difference.prev();
                        for (int j = 0; j < difference.length(); j++) {
                            result = difference.curr.element() + result;
                            difference.next();
                        }
                    } else if (subcount >= 1) {
                        // If we have added before, change the result to fit.
                        result = "";
                        for (int j = 0; j < difference.length(); j++) {
                            result = difference.curr.element() + result;
                            difference.next();
                        }
                    }
                    else {
                        for (int j = 0; j < difference.length(); j++) {
                            result = difference.curr.element() + result;
                            difference.next();
                        }
                    }

                    // ind counts how many zeroes have to be cut.
                    int ind;
                    for (ind = 0; ind < result.length(); ind++) {
                        // equals() is needed, so wrap the character in
                        // a Character object.
                        Character ch = result.charAt(ind);
                        if (!ch.equals('0')) {
                            break;
                        }
                    }
                    if (result.equals("0"))
                        ind = 0;
                    // The new string has no leading zeroes
                    result = result.substring(ind);
                    subcount++;
                }
                else if (line[i].equals("*")) {
                    if (mulcount >= 1) {
                        int2 = new LList();
                        for (int j = 0; j < result.length(); j++) {
                            int2.insert((int)Integer.parseInt(Character
                                .toString(result.charAt(j))));
                        }
                    }
                    else
                        int2 = (LList)ops.pop();
                    int1 = (LList)ops.pop();
                    int2.moveToStart();
                    int1.moveToStart();
                    LList product;
                    if (bna.comparing(int1, int1.length(), int2, 
                        int2.length()) >= 0)
                        product = bna.multiply(int1, int2);
                    else
                        product = bna.multiply(int2, int1);
                    temp = product;
                    // After adding, make sure we are at the end of
                    // each linked list
                    int2.moveToStart();
                    int1.moveToStart();
                    product.moveToStart();

                    if (mulcount >= 1) {
                        // If we have added before, change the result to fit.
                        result = "";
                        for (int j = 0; j < product.length(); j++) {
                            result += product.curr.element();
                            product.next();
                        }
                    }
                    else {
                        for (int j = 0; j < product.length(); j++) {
                            result += product.curr.element();
                            product.next();
                        }
                    }
                    mulcount++;
                }
                else {
                    // ind counts how many zeroes have to be cut.
                    int ind;
                    for (ind = 0; ind < line[i].length(); ind++) {
                        // equals() is needed, so wrap the character in
                        // a Character object.
                        Character ch = line[i].charAt(ind);
                        if (!ch.equals('0')) {
                            break;
                        }
                    }
                    // The new string has no leading zeroes
                    String newline = line[i].substring(ind);
                    // If it is blank, it itself is zero.
                    if (newline.equals(""))
                        newline = "0";
                    // Append each character into the linked list as an integer
                    for (int j = 0; j < newline.length(); j++) {
                        op.insert((int)Integer.parseInt(Character.toString(
                            newline.charAt(j))));
                    }
                    ops.push(op);
                }
            }
            System.out.println(toprint + "= " + result.toString());
            // If we encounter the end, break.
            if (!filescan.hasNext())
                break;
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
        int1.moveToStart();
        for (int i = 0; i < int1.length(); i++) {
            if ((int)int1.curr.element() < 0) {
                int1.curr.setElement((int)int1.curr.element() * -1);
            }
            int1.next();
        }
        int1.moveToStart();
        int2.moveToStart();
        for (int i = 0; i < int2.length(); i++) {
            if ((int)int2.curr.element() < 0) {
                int2.curr.setElement((int)int1.curr.element() * -1);
            }
            int2.next();
        }
        int2.moveToStart();
        LList sum = new LList();
        // If any operand is zero, return the other integer.
        if (int1.length() == 1 && (int)int1.curr.element() == 0) {
            return int2;
        }
        else if (int2.length() == 1 && (int)int2.curr.element() == 0) {
            return int1;
        }
        int transport = 0;
        // Make sure we are at the start.
        int1.moveToStart();
        int2.moveToStart();
        // a while loop that checks whether int1,int2 and current element are
        // null or not and if its not null then it goes through it
        while (int1 != null && int1.curr.element() != null || int2 != null
            && int2.curr.element() != null || transport != 0) {
            // Values are either the digit or zero.
            int val1;
            if (int1.curr.element() != null)
                val1 = int1 != null && int1.curr != null
                    ? (int)int1.curr.element()
                    : 0;
            else
                val1 = 0;
            int val2;
            if (int2.curr.element() != null)
                val2 = int1 != null && int2.curr != null
                    ? (int)int2.curr.element()
                    : 0;
            else
                val2 = 0;
            // halfed the digit and transport it to the other
            int added = val1 + val2 + transport;
            transport = added / 10;
            added %= 10;
// moves to the next
            int1.next();
            int2.next();
            sum.insert(added);
        }
        // returns the sum
        return sum;
    }


    /**
     * Subtracts two integers represented as linked lists and prints the output.
     *
     * @param int1
     *            is the first operand. int2 will be subtracted from this.
     * @param int2
     *            is the second operand. int1 will be subtracted by this.
     * @return LList with difference
     */
    public LList subtract(LList int1, LList int2) {
        // disable negative numbers
        int1.moveToStart();
        for (int i = 0; i < int1.length(); i++) {
            if ((int)int1.curr.element() < 0) {
                int1.curr.setElement((int)int1.curr.element() * -1);
            }
            int1.next();
        }
        int1.moveToStart();
        int2.moveToStart();
        for (int i = 0; i < int2.length(); i++) {
            if ((int)int2.curr.element() < 0) {
                int2.curr.setElement((int)int1.curr.element() * -1);
            }
            int2.next();
        }
        int2.moveToStart();
        // zero check
        if (int1.length() == 1 &&(int)int1.curr.element() == 0)
            return int2;
        else if (int2.length() == 1 &&(int)int2.curr.element() == 0)
            return int1;
        // by calling upon the comparison helper it then compares the length so
        // that it can know what number is greater then it calls the subtracter
        // method and outputs the solution
        int comparision = comparing(int1, int1.length(), int2, int2.length());
        int1.moveToStart();
        int2.moveToStart();
        // if int2 is greater than int1
        if (comparision > 0) {
            return subtracter(int1, int2);

        }
        else {
            // if int2 is greater than int1 then add a negative sign to the
            // solution
            LList solution = subtracter(int2, int1);
// solution.moveToEnd();
// solution.prev();
// solution.curr.setElement(-1 * (int)solution.curr.element());
            return solution;
        }

    }


    /**
     * Subtraction helper
     *
     * @param int1
     *            int1
     * @param int2
     *            int2
     * @return LList subtracted
     */
    private LList subtracter(LList int1, LList int2) {
        // holds the result
        LList difference = new LList();
        LList curr = difference;
        // borrows from the last subtraction
        int transport = 0;
        // a while loop that checks whether int1,int2 and current element are
        // null or not and if its not null then it goes through it
        while (int1 != null && int1.curr != null && int1.curr.element() != null
            || int2 != null && int2.curr != null && int2.curr.element() != null
            || transport != 0) {
            // gets value from int1 or 0 if int1 is null
            int val1;
            // check if the current element is null or not
            if (int1.curr.element() != null && int1.curr != null)
                val1 = int1 != null && int1.curr != null
                    ? (int)int1.curr.element()
                    : 0;
            else
                val1 = 0;
            // gets value from int2 or 0 if int2 is null
            int val2;
            // check if the current element is null or not
            if (int2.curr.element() != null && int2.curr != null)
                val2 = int1 != null && int2.curr != null
                    ? (int)int2.curr.element()
                    : 0;
            else
                val2 = 0;
            // compute the difference and stores it
            int subtracted = val1 - val2 - transport;
            // if the subtract value is less than 0
            if (subtracted < 0) {
                subtracted += 10;
                transport = 1;
            }
            else {
                transport = 0;
            }
            // adding the subtracted value to the result list
            curr.insert(subtracted);
            // moves to the next digits in int1 and int2
            if (int1 != null && int1.curr != null)
                int1.next();
            if (int2 != null && int2.curr != null)
                int2.next();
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


    /**
     * a helper function that compares two numbers int1 && int2
     *
     * @param num1
     * @param length1
     * @param num2
     * @param length2
     * @return
     */
    // a private method that compares the number so that when subtracting we can
    // subtract smaller number from the greater number
    private int comparing(LList num1, int length1, LList num2, int length2) {
        num1.moveToEnd();
        num1.prev();
        num2.moveToEnd();
        num2.prev();
        // checks if the length of the first number is greater than the length
        // of the second number and returns 1 if its greater
        if (length1 > length2) {
            return 1;
        }
        // checks if the length of the first number is less than the length of
        // the second number and returns -1 if it is less
        else if (length1 < length2) {
            return -1;

        }
        else {
            // a while loop that checks if num1 ,num2 and curr element are null
            // or not
            while ((num1 != null && num2 != null && num1.curr != null
                && num2.curr != null && num1.curr.element() != null && num2.curr
                    .element() != null) && num1.head.next() != num1.curr && num2.head.next() != num2.curr) {
                int number1 = (int)num1.curr.element();
                int number2 = (int)num2.curr.element();
                // if num1 is greater than num2 then return 1
                if (number1 > number2) {
                    return 1;
                }
                // if num1 is less than num2 then return 0
                else if (number1 < number2) {
                    return 0;
                }
                num1.prev();
                num2.prev();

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
        int1.moveToStart();
        for (int i = 0; i < int1.length(); i++) {
            if ((int)int1.curr.element() < 0) {
                int1.curr.setElement((int)int1.curr.element() * -1);
            }
            int1.next();
        }
        int1.moveToStart();
        int2.moveToStart();
        for (int i = 0; i < int2.length(); i++) {
            if ((int)int2.curr.element() < 0) {
                int2.curr.setElement((int)int1.curr.element() * -1);
            }
            int2.next();
        }
        int2.moveToStart();
        LList product = new LList();
        LList sum = new LList();
        // If any operand is zero, return zero.
        if (int1.length() == 1 && (int)int1.curr.element() == 0 || int2
            .length() == 1 && (int)int2.curr.element() == 0) {
            product.insert(0);
            return product;
        }
        int transport = 0;
        // Make sure we are at the start.
        int1.moveToStart();
        int2.moveToStart();
        LStack nums = new LStack();
        int hasmultiplied = 0;
        // a while loop that checks whether int1,int2 and current element are
        // null or not and also if transport is 0 or not if all is not null then
        // it goes through it
        while ((int1 != null && int1.curr.element() != null || int2 != null
            || transport != 0) && int2.isAtEnd() != true) {
            for (int i = 0; i < int1.length(); i++) {
                // Values are either the digit or zero.
                int val1;
                // checks if the current element is null or not
                if (int1.curr.element() != null)
                    val1 = int1 != null && int1.curr != null
                        ? (int)int1.curr.element()

                        : 0;
                else
                    val1 = 0;
                int val2;
                // checks if the current element is null or not
                if (int2.curr.element() != null)
                    val2 = int1 != null && int2.curr != null
                        ? (int)int2.curr.element()
                        : 0;
                else
                    val2 = 0;
                // a multiply variable that computes multiplication
                int mult = val1 * val2 + transport;

                transport = mult / 10;

                mult %= 10;

                int1.next();
                // inserts the value obtained via multiplication
                product.append(mult);

            } // end of for loop
            if (transport > 0)
                product.append(transport);
            for (int i = 0; i < hasmultiplied; i++)
                product.insert(0);
            product.moveToStart();
            nums.push(product);
            int1.moveToStart();
            int2.next();
            product = new LList();
            transport = 0;
            hasmultiplied++;
        } // end of while loop

        LList temp = new LList();
        int len = 0;
        while (len <= nums.length()) {
            LList sumint1;
            sumint1 = (LList)nums.pop();
            if (sumint1 == null)
                break;
            len++;
            LList sumint2 = (LList)nums.pop();
            if (sumint2 == null) {
                sumint2 = temp;
            }
            sum = add(sumint1, sumint2);
            temp = sum;
            len++;
        }
        product = sum;

        // returns the product
        return product;
    }

}
