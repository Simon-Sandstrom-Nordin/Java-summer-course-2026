package excercises;

import javax.swing.JOptionPane;

public class HarmonicSeriesCalculator {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter number of terms");
		int n = Integer.parseInt(input);
		double sum = 0;
		
		for (int k = 1; k <= n; k++) {
			sum += 1.0/k;
		}

		JOptionPane.showMessageDialog(null, sum);

	}

}
