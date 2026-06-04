package excercises;

import javax.swing.JOptionPane;

public class GenderConfirmer {

	public static void main(String[] args) {
		int input = JOptionPane.showOptionDialog(null, "Are you a boy or a girl?",
				"Gender selection", JOptionPane.YES_NO_CANCEL_OPTION,
				JOptionPane.QUESTION_MESSAGE,
				null, new Object[] {"Boy", "Girl", "Cancel"}, "Boy");
		
		if (input == -1 || input == 2) {
			JOptionPane.showMessageDialog(null, "Program exited");
			System.exit(0);
		}
		
		String inputString = JOptionPane.showInputDialog("Enter social security number");
		inputString = inputString.substring(11, 12);
		int moduloNumber = Integer.parseInt(inputString);
		if ((moduloNumber % 2 == 1 && input == 0) || (moduloNumber % 2 == 0 && input == 1)) {
			JOptionPane.showMessageDialog(null, "Correct");
		} else JOptionPane.showMessageDialog(null, "Incorrect");
		
	}

}
