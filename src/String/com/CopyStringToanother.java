package String.com;

public class CopyStringToanother {
	
	//copy one string into another string

	public static void main(String[] args) {

		String x = "mbjhfdyafvhkavfa";
				
		char y[] = x.toCharArray();

		int size = y.length;

		char a[] = new char[size];

		for (int i = 0; i < y.length; i++) {

			a[i] = y[i];

		}

		System.out.println(a);
		System.out.println(y);

	}

}
