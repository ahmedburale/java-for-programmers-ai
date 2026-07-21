package Module1ControlStatements;

// Calculate the first power of 2 greater than 1,000,000.
// while Iteration Statement: an iteration statement specifies that a program should repeat
// an action wile some condition remain true.
public class Power {
    public static void main(String[] args) {
        int product = 2;
        int n = 1;

        while (product <= 1_000_000){
            product = 2 * product;
            n = n + 1;
        }
        System.out.printf("%s %d%n%s %d%n",
                "First power of 2 greater than 1,000,000 is", product,
                "which is 2 to the power of", n);
    }

}
