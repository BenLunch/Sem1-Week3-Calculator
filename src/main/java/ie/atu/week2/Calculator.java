package ie.atu.week2;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scan1 =  new Scanner(System.in);

        //Prompt the user for a number.
        System.out.println("Please enter a number: ");
        double firstNum =  scan1.nextDouble();
        System.out.println("You entered: " + firstNum);

        //Prompt the user for a second number.
        System.out.println("Please enter a second number: ");
        double secondNum =  scan1.nextDouble();
        System.out.println("You entered: " + secondNum);

        //Prompt the user for an operation.
        System.out.println("Choose an operation (add, subtract, multiply, divide): ");
        String operation = scan1.next();

        //Perform the operation.
        boolean validOperation = true;
        double result = switch (operation) {
            //Add Num1 to Num2.
            case "add" -> firstNum + secondNum;
            case "subtract" -> firstNum - secondNum;
            default -> {
                System.out.println("Invalid operation");
                validOperation = false;
                yield 0;
            }
        };
        //Print the result if operation is valid.
        if (validOperation) {
            System.out.println("The result is: " + result);
        }
        //If Entered number is invalid
        else {
            System.out.println("Operation cancelled due to previous error");
        }
        //Close scan1, prevent resource leak, good coding practice.
        scan1.close();
    }
}
