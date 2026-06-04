package lectures;

import javax.swing.JOptionPane;
import java.util.*;

public class InputMismatchCatch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Integer answer = null;
		boolean searching = true;
		
		while (searching) {
			try {
                System.out.print("Enter a number: ");
				answer = sc.nextInt();
				searching = false;
			} catch (InputMismatchException im) {
				System.out.println("im");
				sc.next();
			}
		}
		
		JOptionPane.showMessageDialog(null, answer);
		sc.close();
		
	}
	
}
