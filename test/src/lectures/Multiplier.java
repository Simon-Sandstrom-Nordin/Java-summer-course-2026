package lectures;

import javax.swing.JOptionPane;

public class Multiplier {

	public static void main(String[] args) {
		String input; 
		double decimalNumber;
		boolean multiplying = true;
		
		while (multiplying) {
			input = JOptionPane.showInputDialog("Enter number:");

			try {
				if (input.equals("q")) {
					multiplying = false;
					break;
				}
				decimalNumber = Double.parseDouble(input);
				JOptionPane.showMessageDialog(null, decimalNumber * decimalNumber);
			} catch(Exception e) {
			JOptionPane.showMessageDialog(null, "Error " + e);
			}
		
		}

	}
}
