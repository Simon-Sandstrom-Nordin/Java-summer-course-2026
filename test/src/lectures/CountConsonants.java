package lectures;

import javax.swing.*;

public class CountConsonants {

	public static void main(String[] args) {
		String sentence, consonants = "bcdfghjklmnpqrstvwxz";
		Integer consonantCount = 0;

		sentence = JOptionPane.showInputDialog("Enter sentence:");
		
		for (int i = 0; i < sentence.length(); i++) {
			for (int j = 0; j < consonants.length(); j ++) {
				if (sentence.charAt(i) == consonants.charAt(j)) {
					consonantCount ++;
				}
			}
		}
		
		JOptionPane.showMessageDialog(null, consonantCount);
		
	}

}
