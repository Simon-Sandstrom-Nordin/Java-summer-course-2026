package excercises;

import javax.swing.JOptionPane;

public class PhoneBillCalculator {

	public static void main(String[] args) {
		String input1 = JOptionPane.showInputDialog("Enter number of minutes called:");
		String input2 = JOptionPane.showInputDialog("Ente the rate in kronor per minute:");
		double minutes = Double.parseDouble(input1);
		double rate = Double.parseDouble(input2);
		double cost = minutes*rate;
		
		if (cost >= 1000)
			cost = cost * .9;
		JOptionPane.showMessageDialog(null, "Your bill is " + cost + " kronor.");

	}

}
