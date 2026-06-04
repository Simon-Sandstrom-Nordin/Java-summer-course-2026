package lectures;

import javax.swing.JOptionPane;

public class FahrenheitToKelvin {

	public static void main(String[] args) {
		String input;
		Integer fahrenheit;
		
		input = JOptionPane.showInputDialog("Enter degrees in fahrenheit.");
		
		fahrenheit = Integer.parseInt(input);

		JOptionPane.showMessageDialog(null, (fahrenheit - 32) / 1.8 + 273.15);
		
	}

}
