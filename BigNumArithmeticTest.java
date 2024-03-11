


import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test BigNumArithmetic.java
 * 
 * @author Yonatan Asfaw
 */
public class BigNumArithmeticTest {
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
