package excercises;

import javax.swing.JOptionPane;

// Program that calculates the number of bounces until a ball is still

public class BallBouncer {

	public static void main(String[] args) {
		while (true) {
			String input = JOptionPane.showInputDialog("Enter height in m");
			if (input == null) break;
			double height = Double.parseDouble(input);
			double minHeight = 0.01;
			int counter = 0;
			
			while (height > minHeight) {
				height *= .7;
				counter += 1;
			}
	
			JOptionPane.showMessageDialog(null, "It took " + counter + " bounces.");
		}
	}

}
