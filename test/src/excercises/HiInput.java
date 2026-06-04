package excercises;

import javax.swing.JOptionPane;

/* Reads in first and last name and greets the user
 */

public class HiInput {

	public static void main(String[] args) {
		String firstName, lastName, greeting;
		
		firstName = JOptionPane.showInputDialog("Enter first name");
		lastName = JOptionPane.showInputDialog("Enter last name");
		greeting = "Hello " + lastName + " " + firstName;
		JOptionPane.showMessageDialog(null, greeting);
			
	}

}
