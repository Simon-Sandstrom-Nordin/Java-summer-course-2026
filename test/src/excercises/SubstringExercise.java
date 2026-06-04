package excercises;

import javax.swing.JOptionPane;

public class SubstringExercise {
	
	public static void main(String[] args) {
		String a = "Programspråk", b;
		
		b = a.substring(4, 8) + a.charAt(5);
		JOptionPane.showMessageDialog(null, b);
		
	}
	
	
}
