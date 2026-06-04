package lectures;

import javax.swing.JOptionPane;

public class ToCapital {

	public static void main(String[] args) {
		String answer;
		
		answer = JOptionPane.showInputDialog(null, "Enter characters.");
		
		JOptionPane.showMessageDialog(null, answer.toUpperCase());

	}

}
