package excercises;

import javax.swing.JOptionPane;

public class CircleCalculations {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter radius:");
		double radius = Double.parseDouble(input);
		if (radius <= 0) {
			JOptionPane.showMessageDialog(null, "Radius not strictly positive");
			System.exit(0);
		}
		
		double pi = 3.1415926536;
		
		JOptionPane.showMessageDialog(null, "Circumference is: " + radius*2*pi + "\nArea is: " + radius*radius*pi);

	}

}
