import javax.swing.JOptionPane;
/**
 * ProgChall4 does the following:
 * 1) Gets a 3 exam score values from the user.
 * 2) Adds the 3 exam scores together and divides by 3 to get the overall grade.
 * 3) Uses if and else if statements to determine the class letter grade with the number grade.
 * 4) Prints both the average score and the overall letter grade back to the user.
 *
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/19/2025
 */

public class ProgChall4
{
    public static void main(String[] args)
    {
        int exam1, exam2, exam3;
        String temp;
        double avg;
        char grade;
        
        temp = JOptionPane.showInputDialog("Enter Exam 1 Score: ");
        exam1 = Integer.parseInt(temp);
        
        temp = JOptionPane.showInputDialog("Enter Exam 2 Score: ");
        exam2 = Integer.parseInt(temp);
        
        temp = JOptionPane.showInputDialog("Enter Exam 3 Score: ");
        exam3 = Integer.parseInt(temp);
        
        avg = (double)(exam1 + exam2 + exam3)/3.0;
        
        if (avg >= 90)
            grade = 'A';
        else if (avg >= 80)
            grade = 'B';
        else if (avg >= 70)
            grade = 'C';
        else if (avg >= 60)
            grade = 'D';
        else
            grade = 'F';
            
        JOptionPane.showMessageDialog(null, "With an avg score of " + 
                                      String.format("%.1f", avg) +
                                      "\nYour grade is: " + grade);
    }
}