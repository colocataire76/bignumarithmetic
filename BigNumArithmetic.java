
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
                    if (Integer.parseInt(Character.toString(line[i].charAt(j))) == 0 && Integer.parseInt(Character.toString(line[i].charAt(j++))) == 0) {
                        j++;
                    }
                    if (Integer.parseInt(Character.toString(line[i].charAt(j))) >= 1) {
                        ints.append(Integer.parseInt(Character.toString(line[i].charAt(j))));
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
     * @param int1 is the first operand. int2 will be added to this.
     * @param int2 is the second operand. This will be added to int1.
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
     * @param int1 is the first operand. int2 will be subtracted from this.
     * @param int2 is the second operand. int1 will be subtracted by this.
     */
    public void subtract(LList int1, LList int2) {
        LList difference = new LList();
    }

    /**
     * Multiplies two integers represented as linked lists and prints the output.
     * @param int1 is the first operand. This will be multiplied by int2.
     * @param int2 is the second operand. int1 will be multiplied by this.
     */
    // a function that compute multiplication and returns value
    public LList multiply(LList int1, Link int2) {
        //a node/place to hold the result
        LList place = new LList(0);
        LList curr=place;
        int position =0;

        while(int1 != null){
            // a temporary pointer for traversing the result list
            Link temp=place.head;
            //transports from the previous multiplication
            int transport=0;
        //changes the position to the right for each new digit in int1
            for(int i=0;i< position;i++){
               temp=temp.next();
            }
            while(int2 != null){
                //multiplies
                int product =(int)int1.curr.element()*(int)int2.curr.element()+ transport;
                //updates the transport
                transport=product/10;
                //update the result digit
                product%=10;
//this is for creating a new node if the current position in the result is empty
                if(temp.next()==null){
                    temp.setNext(new Link(product,null));
                }else{
                    //or else updates the current digit in the result
                    temp.next().setElement((int)temp.next().element()+product);
                }
                //moves to the neew digit in the result list
                temp=temp.next();
                int2=int2.curr.next();

            }
            //updates the result for next digit in int1
            if(transport>0){
                temp.setNext(new Link(transport,null));

        }
            //moves to the next digit in int1
            int1.curr=int1.curr.next();
            //resets int2 to the beginning of int2
            int2.curr=place.head;
            //updates;
            position++;



        }
        //returns the result
        return place;
    }

}