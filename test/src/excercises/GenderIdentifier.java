package excercises;

import javax.swing.JOptionPane;

public class GenderIdentifier {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter social security number YYYYMMDD-NNNN");
		
		switch (input.charAt(11)) {
			case '0': case '2': case '4': case '6': case '8':
				JOptionPane.showMessageDialog(null, "Woman");
			default:
				JOptionPane.showMessageDialog(null, "Man");

		}
			
	}

}
