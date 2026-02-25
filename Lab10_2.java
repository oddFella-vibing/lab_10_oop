
import java.util.InputMismatchException;
import java.util.Scanner;

public class Lab10_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] randomArr = new int[100];
        for (int i = 0; i < 100; i++) {
            randomArr[i] = (int) (Math.random() * 1000);
        }
        try {
            System.err.println("Enter an index (0-99) : ");
            int inputIndex = input.nextInt();
            System.out.println("The value at chosen index is " + randomArr[inputIndex]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("You refered to index that doesn't exist. ");
        } catch (InputMismatchException ex) {
            System.out.println("Invalid input type.");
        }

    }

}
// (ArrayIndexOutOfBoundsException) Write a program that meets the following
// requirements:
// • Creates an array with 100 randomly chosen integers.
// • Prompts the user to enter the index of the array, then displays the
// corresponding element value. If the specified index is out of bounds, display
// the message "Out of Bounds".