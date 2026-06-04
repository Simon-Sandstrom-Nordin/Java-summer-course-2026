package excercises;

import javax.swing.JOptionPane;

public class FahrenheitToCelcius {
	
	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter degrees in Fahrenheit");
		double fahrenheit = Double.parseDouble(input);
		double celsius = (fahrenheit - 32) * 5/9;
		
		JOptionPane.showMessageDialog(null, String.format("%.3f fahrenheit equals %.3f celsius", fahrenheit, celsius));
		
	}

}
