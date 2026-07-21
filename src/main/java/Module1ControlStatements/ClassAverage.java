package Module1ControlStatements;

// We use counter-controlled iteration to input the grades one ata time.
// This technique uses a variable called a counter (or control variable)
// to control the number of times statements will execute.
// Counter-controlled iteration is also called definite iteration because
// the number of iterations is known before the loop executes.

// solve the class-average problem using counter-controlled iteration.

import java.util.Scanner;

public class ClassAverage {
    public static void main(String[] args) {
        // create Scanner to obtain input from command window
        Scanner input = new Scanner(System.in);

        // initialization phase
        int total = 0; // initialize sum of grades entered by the user
        int gradeCounter = 1; // initialize grade number to be entered next

        // processing phase uses counter-controlled iteration
        while (gradeCounter <= 10){
            System.out.println("Enter grade: "); // prompt for input
            int grade = input.nextInt(); // input the grade
            total = total + grade; // add grade to the total
            gradeCounter = gradeCounter + 1; // increment counter by 1
        }
        // termination phase
        int average = total / 10; // integer division yields integer result

        // display total and average of grades
        System.out.printf("%nTotal of all 10 grades is %d%n", total);
        System.out.printf("Class average is %d%n", average);

    }
}
