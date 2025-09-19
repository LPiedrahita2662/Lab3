import java.util.Scanner;
/**
 * Sorting does the following:
 * 1) Gets a 3 integer inputs from the user.
 * 2) Uses nested if statements to determine the minimum, mid, and maximum values of the list of 3 integers.
 * 3) Prints the orginal three integers in increasing order.
 *
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/19/2025
 */

public class Sorting
{
    public static void main(String[] args)
    {
        int n1, n2, n3;
        int min, mid, max;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter 3 integers to sort: ");
        
        n1 = keyboard.nextInt();
        n2 = keyboard.nextInt();
        n3 = keyboard.nextInt();
        
        if (n1 <= n2 && n1 <= n3)
        {
            min = n1;
            if (n2 <= n3)
            {
                mid = n2;
                max = n3;
            }
            else
            {
                mid = n3;
                max = n2;
            }
        }
        else if (n2 <= n3)
        {
            min = n2;
            if (n1 <= n3)
            {
                mid = n1;
                max = n3;
            }
            else
            {
                mid = n3;
                max = n1;
            }
        }
        else
        {
            min = n3;
            if (n1 <= n2)
            {
                mid = n1;
                max = n2;
            }
            else
            {
                mid = n2;
                max = n1;
            }
        }
        
        System.out.println("The numbers sorted in increasing order is: " + min + ", " + mid + 
                           ", " + max);
                                
    }
}