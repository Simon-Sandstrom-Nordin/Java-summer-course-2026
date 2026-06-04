package excercises;

import javax.swing.JOptionPane;

public class SumOfSquares {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter number of terms");
		int n = Integer.parseInt(input);
		int sum = 0;
		
		for (int k = 1; k <= n; k++) {
			sum += k*k;
		}

		JOptionPane.showMessageDialog(null, sum);
		
	}

}
