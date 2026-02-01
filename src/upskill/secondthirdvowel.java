package upskill;

public class secondthirdvowel {

	public static void main(String[] args) {

		String str = "programming";

		String vowel = "AEIOUaeiou";

		int count = 0;

		for (int i = 0; i < str.length(); i++) {

			char c = str.charAt(i);

			if (vowel.indexOf(c) != -1) {

				count++;

				if (count == 2 || count == 3) {

					System.out.println(c);
					
				}
			}

		}

	}

}
