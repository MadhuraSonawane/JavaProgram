package String.com;

public class SortAlphabeticalString {

	public static void main(String[] args) {

		String str = "java";
		char temp;

		char Arr[] = str.toCharArray();

		for (int i = 0; i < Arr.length; i++) {

			for (int j = i + 1; j < Arr.length; j++) {

				if (Arr[i] > Arr[j]) {

					temp = Arr[i];

					Arr[i] = Arr[j];

					Arr[j] = temp;

				}

			}

		}

		System.out.println(new String(Arr));

	}

}
