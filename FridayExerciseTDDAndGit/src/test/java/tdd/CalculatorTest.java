package tdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calculator = new Calculator();

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
    }

    @Test
    void add(){
        int actual = calculator.calcAdd(2, 2);
        int expected = 4;
        assertEquals(actual, expected);
    }

    @Test
    void substract(){
        int actual = calculator.calcSubstract(2, 2);
        int expected = 0;
        assertEquals(actual, expected);
    }

    @Test
    void multiply(){
        int actual = calculator.calcMultiply(2, 2);
        int expected = 4;
        assertEquals(actual, expected);
    }

    @Test
    void divide(){
        int actual = calculator.calcDivide(2, 2);
        int expected = 1;
        assertEquals(actual, expected);
    }


}
