package excercises;

import java.text.Collator;

import javax.swing.JOptionPane;

public class AlphabeticSorting {

	public static void main(String[] args) {
		String name1 = JOptionPane.showInputDialog("Enter name 1");
		String name2 = JOptionPane.showInputDialog("Enter name 2");
		Collator col = Collator.getInstance();
		col.setStrength(Collator.SECONDARY);
		
		if (col.compare(name1, name2) < 0) {
			JOptionPane.showMessageDialog(null, name1 + "\n" + name2);
		} else {
			if (col.compare(name1, name2) == 0)
				System.out.println("Equal");
			JOptionPane.showMessageDialog(null, name2 + "\n" + name1);
		}
				
	}

}
