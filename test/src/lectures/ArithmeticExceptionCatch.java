package lectures;

import javax.swing.JOptionPane;

public class ArithmeticExceptionCatch {

	public static void main(String[] args) {
		try {
			double a = 1/0;
		} catch(ArithmeticException ae) {
			JOptionPane.showMessageDialog(null, "ae");
		}

	}

}
