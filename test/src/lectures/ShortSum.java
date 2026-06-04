package lectures;

import javax.swing.*;

public class ShortSum {

	public static void main(String[] args) {
		String input1, input2;
		double number1, number2;
		Integer sum;
		
		input1 = JOptionPane.showInputDialog("Enter first number.");
		input2 = JOptionPane.showInputDialog("Enter second number.");
		
		number1 = Double.parseDouble(input1);
		number2 = Double.parseDouble(input2);
		
		sum = (int)(number1 + number2);
		
		JOptionPane.showMessageDialog(null, number1 +" "+ number2 +" "+ sum);
		
	}
	
}
