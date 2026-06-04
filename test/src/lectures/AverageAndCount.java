package lectures;

import javax.swing.*;

public class AverageAndCount {

	public static void main(String[] args) {
		int n = 0;
		double average = 0;
		String input = "";	// placeholder
		
		while (input != null) {
			input = JOptionPane.showInputDialog("Enter number:");
			
			if (input != null) {
				n ++;
				average = ((n-1)*average + Integer.parseInt(input))/n;
			}
			
		}
		
		JOptionPane.showMessageDialog(null, n +" "+ average);
		
	}

}
