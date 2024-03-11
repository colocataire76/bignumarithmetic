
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
        String[] args = new String[1];
        args[0] = "Input.txt";
        BigNumArithmetic.main(args);
        assertEquals(true, true);
    }
    
    //tests for addition
    @Test
    public void addTest(){
        BigNumArithmetic main = new BigNumArithmetic();
        LList add1 = new LList();
        add1.insert(1);
        add1.insert(0);
        add1.insert(0);
        LList add2 = new LList();
        add2.insert(2);
        add2.insert(2);
        add2.insert(2);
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
        
    }
    
    //tests for multiplication
    @Test
    public void multiplyTest(){

    }
}
