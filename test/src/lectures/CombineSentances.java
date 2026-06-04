package lectures;

import javax.swing.*;

public class CombineSentances {

	public static void main(String[] args) {
		
		String answer1, answer2;
		
		answer1 = JOptionPane.showInputDialog(null, "Enter sentance 1.");
		answer2 = JOptionPane.showInputDialog(null, "Enter sentance 2.");
		
		JOptionPane.showMessageDialog(null, answer1 + answer2);
		
	}
	
}
