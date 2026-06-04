package lectures;

import javax.swing.*;

public class CountCharacters {
	
	public static void main(String[] args) {
		String answer;
		Integer characters;
		
		answer = JOptionPane.showInputDialog(null, "Enter string.");
		characters = answer.length();
		
		JOptionPane.showMessageDialog(null, "You wrote " +
				characters + " characters.");

	}

}
