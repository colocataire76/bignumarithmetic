package bignumarithmetic; // REMOVE THIS LINE BEFORE SUBMITTING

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
     * @param args should be one file.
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
        
        
        Integer test;
        LStack ops = new LStack();
        LList int1 = new LList();
        LList int2 = new LList();
        
        try {
            filescan.close();
            file.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public int add(LList int1, LList int2) {
        return (Integer)null;
    }
    
    public int subtract(LList int1, LList int2) {
        return (Integer)null;
    }
    
    public int multiply(LList int1, LList int2) {
        return (Integer)null;
    }

}
