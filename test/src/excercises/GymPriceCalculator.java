package excercises;

import javax.swing.JOptionPane;

public class GymPriceCalculator {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter the price for a year card");
		double yearCardCost = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter price for a single visit");
		double entryCost = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter number of visits");
		int visits = Integer.parseInt(input);
		
		if (entryCost * visits > yearCardCost)
			JOptionPane.showMessageDialog(null, "Year card is better");
		else if (entryCost * visits < yearCardCost)
			JOptionPane.showMessageDialog(null, "Single visit tickets are better");
		else
			JOptionPane.showMessageDialog(null, "Card or ticket doesn't matter price-wise");
		
	}
	
}
