package String.com;

public class DuplicateCharInString {

	public static void main(String[] args) {

		String str = "programmimg";

		char[] Arr = str.toCharArray();

		StringBuilder sb = new StringBuilder();

		
		for (int i = 0; i < Arr.length; i++) {
			
			boolean repeated = false;

			for (int j = i + 1; j < Arr.length; j++) {

				if (Arr[i] == Arr[j]) {

					repeated = true;
					break;

				}

			}
			if (!repeated) {

				sb.append(Arr[i]);

			}

		}

		System.out.println(sb);

	}

}
