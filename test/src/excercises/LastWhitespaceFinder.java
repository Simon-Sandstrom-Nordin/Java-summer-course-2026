package excercises;

import javax.swing.JOptionPane;

public class LastWhitespaceFinder {

	public static void main(String[] args) {
		String s = JOptionPane.showInputDialog("Enter a text");
		int location = -1;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ' || s.charAt(i) == '\t') {
				location = i; 
			}
		}
		
		if (location == -1) {
			JOptionPane.showMessageDialog(null, "No whitespaces");
		} else {
			JOptionPane.showMessageDialog(null, "Last whitespace is on index " + location);
		}

	}

}
