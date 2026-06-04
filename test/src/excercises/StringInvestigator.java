package excercises;

import javax.swing.JOptionPane;

public class StringInvestigator {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter sentence: ").trim();
		int length = input.length();
		int i = input.indexOf(" ");
		int j = input.lastIndexOf(" ");
		String firstWord = input.substring(0, i).trim();
		String secondWord = input.substring(j+1).trim();
		
		JOptionPane.showMessageDialog(null, "You entered a sentence with " + length + " characters\n" +
				"First word was " + firstWord + "\n" + "Second word was " + secondWord);
		
	}
	
}
