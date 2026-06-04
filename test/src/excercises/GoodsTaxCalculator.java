package excercises;

import javax.swing.JOptionPane;

public class GoodsTaxCalculator {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter price:");
		double price = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter goods tax percentage:");
		int taxPercentage = Integer.parseInt(input);
		
		double originalPrice = price / (1 + taxPercentage/100.0);
		double tax = originalPrice * taxPercentage / 100.0;
		JOptionPane.showMessageDialog(null, originalPrice + " " + tax);

	}

}
