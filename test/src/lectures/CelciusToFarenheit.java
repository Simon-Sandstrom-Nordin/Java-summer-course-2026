package lectures;

import javax.swing.JOptionPane;

public class CelciusToFarenheit {

	public static void main(String[] args) {
		String input;
		Integer celsius;
		
		input = JOptionPane.showInputDialog("Enter degrees in Celsius.");
		
		celsius = Integer.parseInt(input);

		JOptionPane.showMessageDialog(null, celsius * 1.8 + 32);
		
	}

}
