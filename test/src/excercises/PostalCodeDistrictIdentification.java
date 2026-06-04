package excercises;

import javax.swing.JOptionPane;

public class PostalCodeDistrictIdentification {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter postal code");
		input = input.substring(0, 2);
		int districtNumber = Integer.parseInt(input);
		
		if (districtNumber == 65 || districtNumber == 66 || (20 <= districtNumber && districtNumber <= 62)) {
			JOptionPane.showMessageDialog(null, "District is Götaland");
		} else if (districtNumber >= 80) {
			JOptionPane.showMessageDialog(null, "District is Norrland");
		} else {
			JOptionPane.showMessageDialog(null, "District is Svealand");
		}
		
	}
	
}
