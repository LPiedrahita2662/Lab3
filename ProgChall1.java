import java.util.Scanner;
/**
 * ProgChall1 does the following:
 * 1) Gets a number input from the user, prompting it to between 1 and 3.
 * 2) Uses a switch statement to determine the programs output depending on the number.
 * 3) Prints either the number entered or an error message if user's number isn't between 1 and 3.
 *
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/19/2025
 */

public class ProgChall1
{
    public static void main(String[] args)
    {
        int number;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter a number between 1 and 3: ");
        number = keyboard.nextInt();
        
        switch (number)
        {
            case 1:
                System.out.println("You entered 1.");
                break;
            case 2:
                System.out.println("You entered 2.");
                break;
            case 3:
                System.out.println("You entered 3.");
                break;
            default:
                System.out.println("You did not enter a number between 1 and 3.");
            
        }
    }
}