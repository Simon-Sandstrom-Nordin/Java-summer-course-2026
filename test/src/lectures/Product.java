package lectures;

import javax.swing.*;

public class Product {

	public static void main(String[] args) {
		
		String input1, input2, input3;
		Integer number1, number2, number3;
		
		input1 = JOptionPane.showInputDialog(null, "Enter first number.");
		input2 = JOptionPane.showInputDialog(null, "Enter second number.");
		input3 = JOptionPane.showInputDialog(null, "Enter third number");
		
		number1 = Integer.parseInt(input1);
		number2 = Integer.parseInt(input2);
		number3 = Integer.parseInt(input3);
		
		JOptionPane.showMessageDialog(null, number1 +" "+ number2 +" "+ number3 +" "+ (number1 + number2)*number3);
			
	}
		
}
