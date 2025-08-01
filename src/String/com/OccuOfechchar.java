package String.com;

public class OccuOfechchar {

	public static void main(String[] args) {

		String s = "Hello testing shastra";
		

		char[] chars = s.toCharArray();

		for (int i = 0; i < chars.length; i++) {

			if (chars[i] == ' ') {

				continue;

			}
			int cnt = 0;

			for (int j = i + 1; j < chars.length; j++) {
				if (chars[i] == chars[j]) {

					cnt++;
					chars[j]=' ';
				}

			}
		System.out.println(chars[i] +": " +cnt);
		}
		

	}

}
