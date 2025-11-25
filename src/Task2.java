import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Stack;

public class Task2 {
    public static void doTask2() {
        Scanner input = new Scanner(System.in);
        IO.println("Enter a number: ");
        String strNumber;
        if (input.hasNextInt()) {
            strNumber = input.next();
        } else {
            throw new InputMismatchException();
        }
        Stack<Character> stack = new Stack<>();
        for(char c : strNumber.toCharArray()) {
            stack.push(c);
        }
        for(int i = 0; i < strNumber.length(); i++) {
            IO.print(stack.pop());
        }
    }
}
