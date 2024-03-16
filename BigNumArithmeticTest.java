
import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test BigNumArithmetic.java
 * WARNING: Do not run with JDK 21. It will not cover.
 * 
 * @author Yonatan Asfaw
 * @author Colin Chu
 */
public class BigNumArithmeticTest {
    // general tests
    @Test
    public void mainTest() {
        // normal test
        String[] args = new String[1];
        args[0] = "Input.txt";
        BigNumArithmetic.main(args);
        // with more than one argument
        args = new String[2];
        args[1] = "";
        BigNumArithmetic.main(args);
        args = new String[1];
        // with something that is not a test file
        args[0] = "adawavaeaw";
        BigNumArithmetic.main(args);
        // with an invalid text file
        args[0] = "jnaijdawda.txt";
        BigNumArithmetic.main(args);
    }
    
    //tests for addition
    @Test
    public void addTest(){
        BigNumArithmetic main = new BigNumArithmetic();
        // add1 = 100
        LList add1 = new LList();
        add1.insert(1);
        add1.insert(0);
        add1.insert(0);
        // add2 = 222
        LList add2 = new LList();
        add2.insert(2);
        add2.insert(2);
        add2.insert(2);
        // sum = 322
        LList sum = main.add(add1, add2);
        sum.moveToStart();
        assertEquals((int)sum.getValue(), 3);
        sum.next();
        assertEquals((int)sum.getValue(), 2);
        sum.next();
        assertEquals((int)sum.getValue(), 2);
    }
    
    //tests for subtraction
    @Test
    public void subtractTest(){
        BigNumArithmetic main = new BigNumArithmetic();
        // sub1 = 5830
        LList sub1 = new LList();
        sub1.insert(-5);
        sub1.insert(8);
        sub1.insert(3);
        sub1.insert(0);
        // sub2 = 410
        LList sub2 = new LList();
        sub2.insert(4);
        sub2.insert(1);
        sub2.insert(0);
        // diff = 5420
        LList diff = main.subtract(sub1, sub2);
        // .subtract() returns a reverse LList.
        diff.moveToStart();
        assertEquals((int)diff.getValue(), 0);
        diff.next();
        assertEquals((int)diff.getValue(), 2);
        diff.next();
        assertEquals((int)diff.getValue(), 4);
        diff.next();
        assertEquals((int)diff.getValue(), 5);
    }
    
    //tests for multiplication
    @Test
    public void multiplyTest(){
        BigNumArithmetic main = new BigNumArithmetic();
        // mul1 = 256
        LList mul1 = new LList();
        mul1.insert(2);
        mul1.insert(-5);
        mul1.insert(6);
        // mul2 = 2
        LList mul2 = new LList();
        mul2.insert(2);
        // prod = 512
        LList prod = main.multiply(mul1, mul2);
        prod.moveToStart();
        assertEquals((int)prod.getValue(), 5);
        prod.next();
        assertEquals((int)prod.getValue(), 1);
        prod.next();
        assertEquals((int)prod.getValue(), 2);
    }
}
