package excercises;

import javax.swing.JOptionPane;

public class GeneratingRandoms {

	public static void main(String[] args) {
		double random0_1 = Math.random();
		int random0_99 = (int)(random0_1 * 100);
		JOptionPane.showMessageDialog(null, random0_99);
		
	}
	
}
