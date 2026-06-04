package lectures;

import javax.swing.*;

public class Sum {

	public static void main(String[] args) {
		
		String input1, input2;
		Integer number1, number2;
		
		input1 = JOptionPane.showInputDialog(null, "Enter first number.");
		input2 = JOptionPane.showInputDialog(null, "Enter second number.");
		
		number1 = Integer.parseInt(input1);
		number2 = Integer.parseInt(input2);
		
		JOptionPane.showMessageDialog(null, number1 +" "+ number2 +" "+ (number1 + number2));
		
	}
	
}
