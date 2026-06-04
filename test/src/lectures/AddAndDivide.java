package lectures;

import javax.swing.*;

public class AddAndDivide {
	
	public static void main(String[] args) {
		String input1, input2;
		double number1, number2;
		
		input1 = JOptionPane.showInputDialog(null, "Enter first number.");
		input2 = JOptionPane.showInputDialog(null, "Enter second number.");

		number1 = Double.parseDouble(input1);
		number2 = Double.parseDouble(input2);
		
		JOptionPane.showMessageDialog(null, number1 +" "+ number2 +" "+ (number1 + number2)/1.8);
		
	}

}
