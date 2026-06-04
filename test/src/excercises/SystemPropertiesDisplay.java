package excercises;

public class SystemPropertiesDisplay {

	public static void main(String[] args) {
		
		System.getProperties().list(System.out);
		System.out.println("You're running " + System.getProperty("os.name"));

	}

}
