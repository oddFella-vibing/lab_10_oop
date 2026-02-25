
import java.util.InputMismatchException;
import java.util.Scanner;

public class Lab10_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean continueInput = true;
        do {
            try {
                System.out.println("Enter two integers :");
                int num1 = input.nextInt();
                int num2 = input.nextInt();
                System.out.print("The sum of " + num1 + " + " + num2 + " = " + (num1 + num2));
                continueInput = false;
            } catch (InputMismatchException e) {
                // TODO: handle exception
                System.out.println("Try again. (" +
                        "Incorrect input: input must be integer)");
                input.nextLine();
            }

        } while (continueInput);

    }

}
