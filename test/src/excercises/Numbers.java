package excercises;

import javax.swing.JOptionPane;

public class Numbers {

	public static void main(String[] args) {
		int i; double d; byte b;
		i = 5; d = -2.9; b = 5;
		i = i + 495;
		d = d + 502.9;
		b += 495;	// Seems to stay in byte and be moduloed.
		
		// i = i + .7;
		i = i + (int) 0.7;	// does nothing
		// b = b + .7;
		b += .7;	// automatic casting to byte (afterwards? byte -> int -> byte?
		b += (byte).7;	// does nothing in comparison
		d = d + .7;
		String s = "";
		
		JOptionPane.showMessageDialog(null, b + " " + s.getClass());
		
		
	}

}
