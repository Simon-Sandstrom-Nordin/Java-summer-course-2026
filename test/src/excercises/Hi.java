package excercises;

import javax.swing.*;
import java.awt.*;

public class Hi {

	public static void main(String[] args) {
		String output;
		output = "Hi " + System.getProperty("user.name");
		JOptionPane.showMessageDialog(null, output);
		Toolkit.getDefaultToolkit().beep();
	}

}
