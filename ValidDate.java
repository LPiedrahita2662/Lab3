import java.util.Scanner;
/**
 * ValidDate does the following:
 * 1) Gets a date from the user in the form mm/dd/yyyy.
 * 2) Uses if statements to determine if the number of days in the inputted month is reasonable, using a switch statement.
 * 3) Prints out the statement on whether the date is valid or not valid and prints the reason why if is invalid.
 *
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/19/2025
 */

public class ValidDate
{
    public static void main(String[] args)
    {
        int month, day, year;
        String temp, output;
        output = "";
        boolean isValid = false;
        
        Scanner keyboard = new Scanner(System.in);
        
        keyboard.useDelimiter("/");
        
        System.out.print("Enter date to validate is mm/dd/yyyy format: ");
        
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        temp = keyboard.nextLine().substring(1);
        year = Integer.parseInt(temp);
        
        if (day < 1)
        {
            output = "Can't have less than 1 day in a month.";
        }
        else if (day > 31)
        {
            output = "Cannot have more than 31 days in any month.";
        }
        else
        {
            switch(month)
            {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12: 
                    isValid = true;
                    break;
                
                case 4:
                case 6:
                case 9:
                case 11:
                    if (day > 30)
                    {
                        output = "Cannot have 31 days in this month.";
                    }
                    else
                    {
                        isValid = true;
                    }
                    break;
                
                case 2:
                    boolean isLeapYear = false;
                    if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0)))
                    {
                        isLeapYear = true;
                        if(isLeapYear)
                        {
                            if (day <= 29)
                            {
                                isValid = true;
                            }
                            else
                            {
                                output = "Cannot have 30 or more days in a leap year.";
                            }
                        }
                    }
                    else
                    {
                        if (day <= 28)
                        {
                            isValid = true;
                        }
                        else
                        {
                           output = "Cannot have 29 or more days in a non-leap year."; 
                        }
                    }
                    break;
                    
                default:
                    output = "Months must be 1 to 12.";
            }
        }
        if(isValid)
            {
                System.out.println(month + "/" + day + "/" + year + " is a valid date.");
            }
            else
            {
                System.out.println(month + "/" + day + "/" + year + " is not a valid date.");
                System.out.println(output);
            }
    }
}