package excercises;

import javax.swing.JOptionPane;

public class RadioactiveDecay {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter number of years of decay");
		double S = Double.parseDouble(input);
		
		double halfLife = 5730;
		double materialConstant = Math.log(2) / halfLife;
		
		double percentageLeft = Math.exp(-materialConstant*S) * 100;
		
		JOptionPane.showMessageDialog(null, percentageLeft);
		
	}

}
