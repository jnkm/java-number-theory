package io.humber.eval;

/**
 * Pure integer arithmetic utilities: GCD, LCM, primality, Fibonacci.
 *
 * <p>All methods are stateless and operate only on primitive numeric types.
 * No I/O, no exec, no crypto, no dynamic class loading, no external dependencies.
 */
public final class NumberTheory {

    private NumberTheory() {}

    /**
     * Returns the greatest common divisor of {@code a} and {@code b}.
     * Both values are treated as non-negative; gcd(0, 0) returns 0.
     */
    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    /**
     * Returns the least common multiple of {@code a} and {@code b}.
     * Returns 0 if either argument is 0.
     */
    public static long lcm(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs(a / gcd(a, b) * b);
    }

    /**
     * Returns {@code true} if {@code n} is a prime number.
     * Values less than 2 return false.
     */
    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }
        if (n < 4) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (long i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the nth Fibonacci number (0-indexed: fib(0)=0, fib(1)=1).
     *
     * @param n non-negative index
     * @throws IllegalArgumentException if n is negative
     */
    public static long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative, got: " + n);
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        long a = 0;
        long b = 1;
        for (int i = 2; i <= n; i++) {
            long c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
