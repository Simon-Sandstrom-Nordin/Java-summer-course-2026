package excercises;

import javax.swing.JOptionPane;

public class SecondsConverter {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter seconds:");
		int seconds = Integer.parseInt(input);
		
		int hours = seconds / 3600; int minutes = (seconds % 3600) / 60; seconds = (seconds % 3600) % 60;
		JOptionPane.showMessageDialog(null, hours + " " + minutes + " " + seconds);

	}

}
