package com.company;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;



import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigInteger;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;
import static org.testng.AssertJUnit.assertEquals;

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
            assertEquals(expected, Main.divisionMethod(x, y));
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
            assertEquals(expected, Main.bitwiseMultiply(x, y));
        }

        @Test
        void testBitwiseMultiplyEdgeCases() {
            assertEquals(Integer.MAX_VALUE, Main.bitwiseMultiply(1, Integer.MAX_VALUE));
            assertEquals(Integer.MIN_VALUE, Main.bitwiseMultiply(1, Integer.MIN_VALUE));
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
            assertEquals(expected, Main.bigIntegerMethod(x, y));
        }

        @Test
        void testBigIntegerMethodLargeNumbers() {
            assertEquals(2147483647, Main.bigIntegerMethod(1, Integer.MAX_VALUE));
            assertEquals(-2147483648, Main.bigIntegerMethod(1, Integer.MIN_VALUE));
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
            assertEquals(expected, Main.arrayApproach(x, y));
        }

        @Test
        void testArrayApproachZero() {
            assertEquals(0, Main.arrayApproach(0, 0));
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
            assertEquals(expected, Main.iterativeMultiply(x, y));
        }

        @Test
        void testIterativeMultiplyLargeNumbers() {
            assertEquals(1000, Main.iterativeMultiply(10, 100));
            assertEquals(-1000, Main.iterativeMultiply(-10, 100));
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
            assertEquals(expected, Main.recursiveMultiply(x, y));
        }

        @Test
        void testRecursiveMultiplyStackSafety() {
            // Тестируем с небольшими числами чтобы избежать StackOverflow
            assertEquals(50, Main.recursiveMultiply(5, 10));
            assertEquals(-50, Main.recursiveMultiply(-5, 10));
        }

        @Test
        void testAllMethodsConsistency() {
            int[][] testCases = {
                    {2, 3}, {-2, 3}, {2, -3}, {-2, -3},
                    {7, 8}, {0, 5}, {5, 0}, {100, 1}
            };

            for (int[] testCase : testCases) {
                int x = testCase[0];
                int y = testCase[1];

                int result1 = Main.divisionMethod(x, y);
                int result2 = Main.bitwiseMultiply(x, y);
                int result3 = Main.bigIntegerMethod(x, y);
                int result4 = Main.arrayApproach(x, y);
                int result5 = Main.iterativeMultiply(x, y);
                int result6 = Main.recursiveMultiply(x, y);

                assertEquals(String.valueOf(result1), result2, "Methods 1 and 2 differ for " + x + " * " + y);
                assertEquals(String.valueOf(result1), result3, "Methods 1 and 3 differ for " + x + " * " + y);
                assertEquals(String.valueOf(result1), result4, "Methods 1 and 4 differ for " + x + " * " + y);
                assertEquals(String.valueOf(result1), result5, "Methods 1 and 5 differ for " + x + " * " + y);
                assertEquals(String.valueOf(result1), result6, "Methods 1 and 6 differ for " + x + " * " + y);
            }
        }

        @Test
        void testBinaryAdd() {
            assertEquals(5, Main.binaryAdd(2, 3));
            assertEquals(10, Main.binaryAdd(7, 3));
            assertEquals(0, Main.binaryAdd(5, -5));
            assertEquals(-2, Main.binaryAdd(3, -5));
        }
    }


