package lectures;

import javax.swing.*;

public class HCounter {

	public static void main(String[] args) {
		Integer length, hCounter = 0;
		String input;
		
		input = JOptionPane.showInputDialog("Enter sentence:");
		length = input.length();

		for (int i = 0; i < length; i ++) {
			if (input.charAt(i) == 'H' || input.charAt(i) == 'h') {
				hCounter ++;
			}
		}
		
		JOptionPane.showMessageDialog(null, hCounter);
		
	}

}
