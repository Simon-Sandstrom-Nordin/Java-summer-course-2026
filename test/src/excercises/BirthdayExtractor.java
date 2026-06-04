package excercises;

import javax.swing.JOptionPane;

public class BirthdayExtractor {

	public static void main(String[] args) {
		String a = " Erik Anderson 860314-2714	";
		a = a.trim();
		int i = a.lastIndexOf(' ') + 1;
		int j = a.indexOf('-');
		// String b = a.substring(i, j);
		String b = a.substring(i + 2, (i + 2) + 2) + " / " + a.substring(i + 4, (i + 4) + 2);
		
		JOptionPane.showMessageDialog(null, b);
		
		
	}
	
}
