package excercises;

import javax.swing.JOptionPane;

public class TriangleIdentifier {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter first side length in m");
		double sideA = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter second side length in m");
		double sideB = Double.parseDouble(input);
		input = JOptionPane.showInputDialog("Enter angle in radians");
		double angle = Double.parseDouble(input);
		
		double sideC = Math.sqrt(sideA*sideA + sideB*sideB - 2*sideA*sideB*Math.cos(angle));
		double tol = 1e-4;
		if (Math.abs(sideA - sideB) < tol && Math.abs(sideA - sideC) < tol) {
			JOptionPane.showMessageDialog(null, "The triangle is equilateral");
		} else if (Math.abs(sideA - sideB) < tol || Math.abs(sideA - sideC) < tol || Math.abs(sideA - sideC) < tol) {
			JOptionPane.showMessageDialog(null, "The triangle is isoceles");
		} else JOptionPane.showMessageDialog(null, "The tringle is scalene");
	
	}

}
