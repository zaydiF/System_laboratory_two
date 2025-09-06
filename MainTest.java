import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigInteger;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @ParameterizedTest
    @CsvSource({
        "5, 4, 20",
        "-5, 4, -20",
        "5, -4, -20",
        "-5, -4, 20",
        "0, 5, 0",
        "5, 0, 0",
        "0, 0, 0",
        "1, 100, 100",
        "100, 1, 100"
    })
    void testDivisionMethod(int x, int y, int expected) {
        System.out.println("Testing divisionMethod(" + x + ", " + y + ") = " + expected);
        int result = Main.divisionMethod(x, y);
        System.out.println("Result: " + result + " | Expected: " + expected);
        assertEquals(expected, result);
        System.out.println("✓ Test passed\n");
    }

    @ParameterizedTest
    @CsvSource({
        "5, 4, 20",
        "-5, 4, -20",
        "5, -4, -20",
        "-5, -4, 20",
        "0, 5, 0",
        "5, 0, 0",
        "0, 0, 0",
        "1, 100, 100",
        "100, 1, 100",
        "123, 456, 56088"
    })
    void testBitwiseMultiply(int x, int y, int expected) {
        System.out.println("Testing bitwiseMultiply(" + x + ", " + y + ") = " + expected);
        int result = Main.bitwiseMultiply(x, y);
        System.out.println("Result: " + result + " | Expected: " + expected);
        assertEquals(expected, result);
        System.out.println("✓ Test passed\n");
    }

    @Test
    void testBitwiseMultiplyEdgeCases() {
        System.out.println("Testing bitwiseMultiply edge cases...");
        
        System.out.println("Testing: bitwiseMultiply(1, Integer.MAX_VALUE)");
        int result1 = Main.bitwiseMultiply(1, Integer.MAX_VALUE);
        System.out.println("Result: " + result1 + " | Expected: " + Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, result1);
        System.out.println("✓ Edge case 1 passed");
        
        System.out.println("Testing: bitwiseMultiply(1, Integer.MIN_VALUE)");
        int result2 = Main.bitwiseMultiply(1, Integer.MIN_VALUE);
        System.out.println("Result: " + result2 + " | Expected: " + Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, result2);
        System.out.println("✓ Edge case 2 passed\n");
    }

    @ParameterizedTest
    @CsvSource({
        "5, 4, 20",
        "-5, 4, -20",
        "5, -4, -20",
        "-5, -4, 20",
        "0, 5, 0",
        "5, 0, 0",
        "0, 0, 0",
        "1, 100, 100",
        "100, 1, 100",
        "123456, 789, 97406784"
    })
    void testBigIntegerMethod(int x, int y, int expected) {
        System.out.println("Testing bigIntegerMethod(" + x + ", " + y + ") = " + expected);
        int result = Main.bigIntegerMethod(x, y);
        System.out.println("Result: " + result + " | Expected: " + expected);
        assertEquals(expected, result);
        System.out.println("✓ Test passed\n");
    }

    @Test
    void testBigIntegerMethodLargeNumbers() {
        System.out.println("Testing bigIntegerMethod with large numbers...");
        
        System.out.println("Testing: bigIntegerMethod(1, Integer.MAX_VALUE)");
        int result1 = Main.bigIntegerMethod(1, Integer.MAX_VALUE);
        System.out.println("Result: " + result1 + " | Expected: " + Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, result1);
        System.out.println("✓ Large number test 1 passed");
        
        System.out.println("Testing: bigIntegerMethod(1, Integer.MIN_VALUE)");
        int result2 = Main.bigIntegerMethod(1, Integer.MIN_VALUE);
        System.out.println("Result: " + result2 + " | Expected: " + Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, result2);
        System.out.println("✓ Large number test 2 passed\n");
    }

    @ParameterizedTest
    @CsvSource({
        "5, 4, 20",
        "-5, 4, -20",
        "5, -4, -20",
        "-5, -4, 20",
        "0, 5, 0",
        "5, 0, 0",
        "1, 100, 100",
        "100, 1, 100"
    })
    void testArrayApproach(int x, int y, int expected) {
        System.out.println("Testing arrayApproach(" + x + ", " + y + ") = " + expected);
        int result = Main.arrayApproach(x, y);
        System.out.println("Result: " + result + " | Expected: " + expected);
        assertEquals(expected, result);
        System.out.println("✓ Test passed\n");
    }

    @Test
    void testArrayApproachZero() {
        System.out.println("Testing arrayApproach(0, 0)");
        int result = Main.arrayApproach(0, 0);
        System.out.println("Result: " + result + " | Expected: 0");
        assertEquals(0, result);
        System.out.println("✓ Zero test passed\n");
    }

    @ParameterizedTest
    @CsvSource({
        "5, 4, 20",
        "-5, 4, -20",
        "5, -4, -20",
        "-5, -4, 20",
        "0, 5, 0",
        "5, 0, 0",
        "0, 0, 0",
        "1, 100, 100",
        "100, 1, 100",
        "10, 10, 100"
    })
    void testIterativeMultiply(int x, int y, int expected) {
        System.out.println("Testing iterativeMultiply(" + x + ", " + y + ") = " + expected);
        int result = Main.iterativeMultiply(x, y);
        System.out.println("Result: " + result + " | Expected: " + expected);
        assertEquals(expected, result);
        System.out.println("✓ Test passed\n");
    }

    @Test
    void testIterativeMultiplyLargeNumbers() {
        System.out.println("Testing iterativeMultiply with larger numbers...");
        
        System.out.println("Testing: iterativeMultiply(10, 100)");
        int result1 = Main.iterativeMultiply(10, 100);
        System.out.println("Result: " + result1 + " | Expected: 1000");
        assertEquals(1000, result1);
        System.out.println("✓ Large number test 1 passed");
        
        System.out.println("Testing: iterativeMultiply(-10, 100)");
        int result2 = Main.iterativeMultiply(-10, 100);
        System.out.println("Result: " + result2 + " | Expected: -1000");
        assertEquals(-1000, result2);
        System.out.println("✓ Large number test 2 passed\n");
    }

    @ParameterizedTest
    @CsvSource({
        "5, 4, 20",
        "-5, 4, -20",
        "5, -4, -20",
        "-5, -4, 20",
        "0, 5, 0",
        "5, 0, 0",
        "0, 0, 0",
        "1, 100, 100",
        "100, 1, 100",
        "3, 3, 9"
    })
    void testRecursiveMultiply(int x, int y, int expected) {
        System.out.println("Testing recursiveMultiply(" + x + ", " + y + ") = " + expected);
        int result = Main.recursiveMultiply(x, y);
        System.out.println("Result: " + result + " | Expected: " + expected);
        assertEquals(expected, result);
        System.out.println("✓ Test passed\n");
    }

    @Test
    void testRecursiveMultiplyStackSafety() {
        System.out.println("Testing recursiveMultiply with stack-safe values...");
        
        System.out.println("Testing: recursiveMultiply(5, 10)");
        int result1 = Main.recursiveMultiply(5, 10);
        System.out.println("Result: " + result1 + " | Expected: 50");
        assertEquals(50, result1);
        System.out.println("✓ Stack-safe test 1 passed");
        
        System.out.println("Testing: recursiveMultiply(-5, 10)");
        int result2 = Main.recursiveMultiply(-5, 10);
        System.out.println("Result: " + result2 + " | Expected: -50");
        assertEquals(-50, result2);
        System.out.println("✓ Stack-safe test 2 passed\n");
    }

    @Test
    void testAllMethodsConsistency() {
        System.out.println("Testing consistency across all multiplication methods...");
        
        int[][] testCases = {
            {2, 3}, {-2, 3}, {2, -3}, {-2, -3},
            {7, 8}, {0, 5}, {5, 0}, {100, 1}
        };

        for (int i = 0; i < testCases.length; i++) {
            int x = testCases[i][0];
            int y = testCases[i][1];
            
            System.out.println("Test case " + (i + 1) + ": " + x + " * " + y);
            
            int result1 = Main.divisionMethod(x, y);
            int result2 = Main.bitwiseMultiply(x, y);
            int result3 = Main.bigIntegerMethod(x, y);
            int result4 = Main.arrayApproach(x, y);
            int result5 = Main.iterativeMultiply(x, y);
            int result6 = Main.recursiveMultiply(x, y);

            System.out.println("Methods results: " + result1 + ", " + result2 + ", " + 
                             result3 + ", " + result4 + ", " + result5 + ", " + result6);
            
            assertEquals(result1, result2, "Methods 1 and 2 differ for " + x + " * " + y);
            assertEquals(result1, result3, "Methods 1 and 3 differ for " + x + " * " + y);
            assertEquals(result1, result4, "Methods 1 and 4 differ for " + x + " * " + y);
            assertEquals(result1, result5, "Methods 1 and 5 differ for " + x + " * " + y);
            assertEquals(result1, result6, "Methods 1 and 6 differ for " + x + " * " + y);
            
            System.out.println("✓ All methods consistent for test case " + (i + 1));
        }
        System.out.println("✓ All consistency tests passed\n");
    }

    @Test
    void testBinaryAdd() {
        System.out.println("Testing binaryAdd helper method...");
        
        int[][] testCases = {
            {2, 3, 5},
            {7, 3, 10},
            {5, -5, 0},
            {3, -5, -2}
        };

        for (int i = 0; i < testCases.length; i++) {
            int a = testCases[i][0];
            int b = testCases[i][1];
            int expected = testCases[i][2];
            
            System.out.println("Testing binaryAdd(" + a + ", " + b + ") = " + expected);
            int result = Main.binaryAdd(a, b);
            System.out.println("Result: " + result + " | Expected: " + expected);
            assertEquals(expected, result);
            System.out.println("✓ Binary add test " + (i + 1) + " passed");
        }
        System.out.println("✓ All binaryAdd tests passed\n");
    }
}
