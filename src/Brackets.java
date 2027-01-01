import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 1. Counts the correct bracket expressions that contain
 * N opening and N closing round brackets.
 *
 * The answer is the N-th Catalan number: 1, 1, 2, 5, 14, 42, ...
 *
 * Why: every non-empty correct expression can be written in exactly one way as
 * "(A)B", where A and B are correct expressions, possibly empty. If A has i pairs,
 * B has the remaining N - 1 - i pairs, so
 *     C(0) = 1,  C(N) = sum of C(i) * C(N - 1 - i) for i = 0..N-1.
 * This is the definition of the Catalan numbers. Their closed form is
 *     C(k) = (2k)! / (k! * (k + 1)!),
 * and dividing C(k + 1) by C(k) gives a recurrence that needs only N steps and no array:
 *     C(k + 1) = C(k) * 2 * (2k + 1) / (k + 2).
 */
public class Brackets {

    public static void main(String[] args) {
        System.out.print("Enter N: ");
        Scanner scanner = new Scanner(System.in);
        String line = scanner.hasNextLine() ? scanner.nextLine() : "";

        try {
            System.out.println(countCorrectExpressions(parseCount(line)));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            // A non-zero exit code tells the caller that the program has failed.
            System.exit(1);
        }
    }

    /** Converts the entered text to N, or throws IllegalArgumentException if it is not valid. */
    static int parseCount(String text) {
        try {
            int n = Integer.parseInt(text.trim());
            if (n >= 0) {
                return n;
            }
        } catch (NumberFormatException e) {
            // Text, a fraction, an empty line or a number that does not fit into int:
            // reported below in the same way as a negative number.
        }
        throw new IllegalArgumentException(
                "N must be an integer from 0 to " + Integer.MAX_VALUE + ", but was \"" + text + "\"");
    }

    /**
     * Returns the number of correct bracket expressions with n pairs of brackets.
     * For n = 0 the result is 1: the empty expression is the only one.
     */
    static BigInteger countCorrectExpressions(int n) {
        // BigInteger is required: the result does not fit into long starting from n = 36.
        BigInteger count = BigInteger.ONE;

        // k is long so that 2 * (2k + 1) cannot overflow int for a large n.
        for (long k = 0; k < n; k++) {
            // Multiply first, divide second: only then is the division always exact.
            count = count.multiply(BigInteger.valueOf(2 * (2 * k + 1)))
                         .divide(BigInteger.valueOf(k + 2));
        }
        return count;
    }
}
