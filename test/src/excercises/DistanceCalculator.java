package excercises;

import javax.swing.*;

public class DistanceCalculator {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter coordinate x1");
		double x1 = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter coordinate y1");
		double y1 = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter coordinate x2");
		double x2 = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter coordinate y2");
		double y2 = Double.parseDouble(input);
		
		double distance = Math.sqrt(Math.pow(x1-x2, 2) + Math.pow(y1-y2, 2));
		JOptionPane.showMessageDialog(null, distance);
		
	}

}
