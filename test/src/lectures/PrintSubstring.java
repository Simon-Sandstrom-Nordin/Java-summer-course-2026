package lectures;

import javax.swing.JOptionPane;

public class PrintSubstring {

	public static void main(String[] args) {
		
		String answer;
		
		answer = JOptionPane.showInputDialog(null, "Enter sentance.");
		
		JOptionPane.showMessageDialog(null, answer.subSequence(0, 5));
		
	}
}
