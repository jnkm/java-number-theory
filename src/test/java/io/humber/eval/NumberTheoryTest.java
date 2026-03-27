package io.humber.eval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberTheoryTest {

    @Test
    void gcd_basicCases() {
        assertEquals(6, NumberTheory.gcd(12, 18));
        assertEquals(1, NumberTheory.gcd(7, 13));
        assertEquals(5, NumberTheory.gcd(0, 5));
        assertEquals(0, NumberTheory.gcd(0, 0));
    }

    @Test
    void gcd_negativeInputsHandled() {
        assertEquals(4, NumberTheory.gcd(-8, 12));
        assertEquals(4, NumberTheory.gcd(8, -12));
    }

    @Test
    void lcm_basicCases() {
        assertEquals(36, NumberTheory.lcm(12, 18));
        assertEquals(0, NumberTheory.lcm(0, 5));
        assertEquals(91, NumberTheory.lcm(7, 13));
    }

    @Test
    void isPrime_basicCases() {
        assertFalse(NumberTheory.isPrime(0));
        assertFalse(NumberTheory.isPrime(1));
        assertTrue(NumberTheory.isPrime(2));
        assertTrue(NumberTheory.isPrime(3));
        assertFalse(NumberTheory.isPrime(4));
        assertTrue(NumberTheory.isPrime(97));
        assertFalse(NumberTheory.isPrime(100));
    }

    @Test
    void fibonacci_sequence() {
        assertEquals(0, NumberTheory.fibonacci(0));
        assertEquals(1, NumberTheory.fibonacci(1));
        assertEquals(1, NumberTheory.fibonacci(2));
        assertEquals(2, NumberTheory.fibonacci(3));
        assertEquals(55, NumberTheory.fibonacci(10));
    }

    @Test
    void fibonacci_negativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> NumberTheory.fibonacci(-1));
    }
}
