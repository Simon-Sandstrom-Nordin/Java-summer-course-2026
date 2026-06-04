package excercises;

import javax.swing.JOptionPane;

public class SphereCalculations {
	
	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter radius");
		double radius = Double.parseDouble(input);
		double volume = Math.pow(radius, 3) * 4 / 3 * Math.PI;
		double area = Math.pow(radius, 2) * 4 * Math.PI;
		
		JOptionPane.showMessageDialog(null, String.format("%.2f %.2f %.2f", radius, volume, area));
		
	}

}
