package lectures;

import javax.swing.JOptionPane;

public class InterestCalculator {

	public static void main(String[] args) {
		double initialDeposit, interest = .032, finalPayout;
		Integer years = 5;
		String input;
		
		input = JOptionPane.showInputDialog("Enter initial deposit:");
		initialDeposit = Double.parseDouble(input);
		
		finalPayout = initialDeposit;
		for (int i = 0; i < years; i ++) {
			finalPayout = finalPayout*(1 + interest);
		}
		
		JOptionPane.showMessageDialog(null, finalPayout);
		
	}

}
