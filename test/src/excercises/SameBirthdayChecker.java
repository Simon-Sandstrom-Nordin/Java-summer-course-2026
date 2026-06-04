package excercises;

import javax.swing.JOptionPane;

public class SameBirthdayChecker {

	public static void main(String[] args) {
		String input1 = JOptionPane.showInputDialog("Enter first person's social security number");
		String input2 = JOptionPane.showInputDialog("Enter second person's social security number");
		
		String substring1 = input1.substring(4, 8);
		String substring2 = input2.substring(4, 8);
		
		if (substring1.equals(substring2))
			JOptionPane.showMessageDialog(null, "Same birthday");
		else
			JOptionPane.showMessageDialog(null, "Different birthday");
		
	}

}
