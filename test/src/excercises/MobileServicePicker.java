package excercises;

import javax.swing.JOptionPane;

// A program that, based on user call time, picks a service provider

public class MobileServicePicker {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter number of minutes");
		double minutes = Double.parseDouble(input);
		
		if (minutes <= 33) {
			JOptionPane.showMessageDialog(null, "Pay in cash");
		} else if (minutes <= 66) {
			JOptionPane.showMessageDialog(null, "Pay normal");
		} else {
			JOptionPane.showMessageDialog(null, "pay plus");
		}

	}

}
