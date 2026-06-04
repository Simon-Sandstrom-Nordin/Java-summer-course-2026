package excercises;

import javax.swing.JOptionPane;

public class GradeCalculator {

	public static void main(String[] args) {
		String input = JOptionPane.showInputDialog("Enter score");
		int score = Integer.parseInt(input);
		String grade = "";
		
		if (score < 25)
			grade = "F";
		else if (score < 30)
			grade = "E";
		else if (score < 35)
			grade = "D";
		else if (score < 40)
			grade = "C";
		else if (score < 45)
			grade = "B";
		else
			grade = "A";
		
		JOptionPane.showMessageDialog(null, "Grade is " + grade);
		
	}
	
}
