package excercises;

import java.util.Calendar;

import javax.swing.*;

public class DateAndTime {

	public static void main(String[] args) {
		String dateAndTime = Calendar.getInstance().getTime().toString();
		JOptionPane.showMessageDialog(null, "Date and Time:\n" + dateAndTime, "Information", JOptionPane.PLAIN_MESSAGE);
		
		String time = dateAndTime.substring(11, 19);
		JOptionPane.showMessageDialog(null, "Time is " + time);
		
	}

}
