package a_Introductory;

public class Fibonacci {
    public int fib(int n) {
        switch (n) {
            case 0: return 0;
            case 1: return 1;
            // BUG FIX: Removed "+ 1". Fibonacci is strictly the sum of the previous two numbers.
            default: return (fib(n - 1) + fib(n - 2));
        }
    }
}
