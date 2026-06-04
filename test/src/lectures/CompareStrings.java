package lectures;

import javax.swing.JOptionPane;
// import java.util.Scanner;

public class CompareStrings {

	public static void main(String[] args) {
		String answer1, answer2;
		
		/*
		Scanner sc = new Scanner(System.in);
		System.out.println("Sentance 1");
		answer1 = sc.nextLine();
		System.out.println("Sentance 2");
		answer2 = sc.nextLine();
		sc.close();
		*/
		
		answer1 = JOptionPane.showInputDialog(null, "Enter first sentence.");
		answer2 = JOptionPane.showInputDialog(null, "Enter second sentance.");
		
		if (answer1.equals(answer2)) {
			JOptionPane.showMessageDialog(null, "True");
			// System.out.println("True");
		} else {
			JOptionPane.showMessageDialog(null, "False");
			// System.out.println("False");
		}
		
		// System.exit(0);
	}
	
}
