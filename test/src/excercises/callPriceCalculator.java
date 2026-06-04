package excercises;

import javax.swing.JOptionPane;

public class callPriceCalculator {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter number of minutes on call");
		double minutes = Double.parseDouble(input);
		int option = JOptionPane.showConfirmDialog(null, "Was the call made during the day?");
		double priceDay = 2.50;
		double priceNight = .50;
		double priceOpening = .60;
		double cost = 0;
		
		if (option == 0) {
			cost = minutes * priceDay + priceOpening;
		} else if (option == 1) {
			cost = minutes * priceNight + priceOpening;
		} else {
			JOptionPane.showMessageDialog(null, "Program exits");
			System.exit(0);
		}

		JOptionPane.showMessageDialog(null, "Cost is " + cost);
		
	}

}
