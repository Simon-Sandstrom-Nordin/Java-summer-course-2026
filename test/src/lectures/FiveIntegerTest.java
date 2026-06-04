package lectures;

import javax.swing.*;

public class FiveIntegerTest {

	public static void main(String[] args) {
		Integer[] list = new Integer[5];
		
		for (int i = 0; i < 5; i++) {
			String input = JOptionPane.showInputDialog("Enter number:");
			Integer inputNumber = Integer.parseInt(input);
			list[i] = inputNumber;
		}
		
		// check all positive
		boolean allPositive = true;
		for (int i = 0; i < 5; i ++) {
			if (list[i] < 0) {
				allPositive = false;
				break;
			}
		}
		
		// check order
		boolean sorted = true;
		for (int i = 0; i < 4; i++) {
			if (list[i] > list [i+1]) {
				sorted = false;
				break;
			}
		}

		JOptionPane.showMessageDialog(null, allPositive + " " + sorted);
		
	}

}
