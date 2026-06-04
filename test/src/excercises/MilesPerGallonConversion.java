package excercises;

import javax.swing.JOptionPane;

public class MilesPerGallonConversion {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter miles/gallon)");
		double milesPerGallon = Double.parseDouble(input);
		double kmPerLitre = milesPerGallon * 1.609 / 3.785;
		
		JOptionPane.showMessageDialog(null, kmPerLitre);
		
	}
	
}
