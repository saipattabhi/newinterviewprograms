package upskill;

public class primecheck {

	public static void main(String[] args) {

		int n = 4;

		boolean status = true;

		if (n <= 1) {

			status = false;
		} else {

			for (int i = 2; i <= Math.sqrt(n); i++) {

				if (n % i == 0) {

					status = false;
				}
			}

		}

		if (status) {

			System.out.println("prime");
		} else {

			System.out.println("not prime");
		}

	}

}
