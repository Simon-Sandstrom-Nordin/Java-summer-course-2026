package playground;

public class ForLoopTesting {

	public static void main(String[] args) {
		for (int k = 0, a = 2; k < 6; k++, ++k, a++) {
			System.out.println(k + a);
		}
		
		for (String k = ""; k.length() < 6; k = k + "1") {
			System.out.println(k);
		}
		
		for (String k = "", h = ""; k.length() < 6; k = k + "1") {
			System.out.println(k);
			h = h + "a";
		}
	
		double res;
		int i;
		for (i = 1, res = 1; i<=2; i ++) {
			System.out.println(i);
			System.out.println(res);
			res *= 2;
		}
		
		System.out.println(res);
	
		String k;
		int s;
		for (k = "", s = 1; k.length() < 6; k = k + "1", s *= 2) {
			System.out.println(k);
		}
	}
	
}
