package excercises;

import javax.swing.JOptionPane;

public class ExtractFirstName {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog(null, "Enter name in format \"last name, first name\"");
		int i = input.indexOf(" ");
		String firstName = input.substring(i+1);
		String capitalFirstName = firstName.toUpperCase();
		JOptionPane.showMessageDialog(null, "Hello "+ capitalFirstName);

	}

}
