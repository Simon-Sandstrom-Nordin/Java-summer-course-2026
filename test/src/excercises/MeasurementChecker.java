package excercises;

import javax.swing.JOptionPane;

public class MeasurementChecker {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter length in mm");
		double length = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter width in mm");
		double width = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter thickness in mm");
		double thickness = Double.parseDouble(input);
		
		if (140 < length && length < 600 && 90 < width && width + length + thickness < 900)
			JOptionPane.showMessageDialog(null, "Measurements are fine.");
		else
			JOptionPane.showMessageDialog(null, "Measurements are problematic.");

	}

}
