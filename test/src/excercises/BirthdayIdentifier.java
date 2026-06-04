package excercises;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class BirthdayIdentifier {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter social security number");
		input = input.substring(4, 8);
		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String formattedDate = today.format(formatter);
		formattedDate = formattedDate.substring(5, 10);
		formattedDate = formattedDate.replace("-", "");

		if (input.equals(formattedDate)) {
			System.out.println("Happy birthday!");
		} else System.out.println("Not your birthday.");

	}

}
