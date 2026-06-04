package excercises;

import javax.swing.JOptionPane;

public class MaxTemperatureExtraction {

	public static void main(String[] args) {
		double max = -273.5;	// approximately absolute zero in Celcius
		String input;
		double answerNumber;
		
		for (int k = 1; k <= 7; k++) {
			input = JOptionPane.showInputDialog("Enter temperature on day " + k);
			answerNumber = Double.parseDouble(input);
			max = Math.max(max,  answerNumber);
		}
		
		JOptionPane.showMessageDialog(null, "Max is " + max);
		
	}

}
