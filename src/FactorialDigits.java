import java.math.BigInteger;

/**
 * Task 3. Finds the sum of the digits in the number 100! (100 factorial).
 * Expected answer: 648.
 */
public class FactorialDigits {

    public static void main(String[] args) {
        System.out.println(sumOfDigits(factorial(100)));
    }

    /** Returns n! = 1 * 2 * ... * n. */
    static BigInteger factorial(int n) {
        // 100! has 158 digits, while long holds at most 19, so BigInteger is required.
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            // BigInteger is immutable: multiply() returns a new object.
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    /** Returns the sum of the decimal digits of a non-negative number. */
    static int sumOfDigits(BigInteger number) {
        int sum = 0;
        for (char digit : number.toString().toCharArray()) {
            // Character codes of '0'..'9' are consecutive, so the difference is the digit value.
            sum += digit - '0';
        }
        return sum;
    }
}
