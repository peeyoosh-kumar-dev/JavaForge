// CommentsDemo - Use single-line, multi-line and Javadoc comments

package basics.structure;

/**
 * Shows how to use single-line, multi-line and Javadoc comments.
 *
 * @author Peeyoosh
 */
public class CommentsDemo {

    /**
     * Adds two numbers.
     *
     * @param a the first number
     * @param b the second number
     * @return the sum of a and b
     */
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // This is a single-line comment.

        /* This is a multi-line comment.
           Java is a platform-independent,
           object-oriented programming language. */

        System.out.println("CommentsDemo");
        System.out.println("Sum = " + add(5, 3));
    }
}

// Output
// CommentsDemo
// Sum = 8