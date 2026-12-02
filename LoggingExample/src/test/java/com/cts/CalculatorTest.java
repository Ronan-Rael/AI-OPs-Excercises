package com.cts;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorTest {
	
    private static Calculator calculator;
	
    @BeforeAll
    static void initializeCalculator() {
        calculator = new Calculator();
    }
    @BeforeEach
    void beforeEach() {
    	System.out.println("before");
    }
    @AfterEach
    void afterEach() {
    	System.out.println("after");
    }
	@Test
	void testAdd() {
		assertEquals(calculator.add(0, 1), 1);
	}
	
    @Test
    void testMultiply() {
        assertEquals(6, calculator.multiply(2, 3));
    }
    
    @Test
    void testIsEven() {
        assertTrue(calculator.isEven(4));
        assertFalse(calculator.isEven(5));
    }

    @Test
    void testGreet() {
        assertEquals("Hello, Java", calculator.greet("Java"));
    }
    @Test
    void testDividePos() {
    	int result = calculator.division(20, 4);
    	assertEquals(result, 5);
    }
    
    @Test
    void testDivideZero() {
    	  try {
              calculator.division(10, 0);
              fail("Expected ArithmeticException was not thrown");
          } catch (ArithmeticException exception) {
        	  assertEquals("Cannot divide by zero", exception.getMessage());
          }
    }

}
