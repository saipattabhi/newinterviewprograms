package upskill;

public class traillingerrorsofarray {

	public static void main(String[] args) {

		int a[] = { 5, 10, 0, 20, 0, 0 };

		int count2 = 0;

		int count5 = 0;

		for (int num : a) {

			if (num % 2 == 0 && num > 0) {

				count2++;

				num /= 2;
			}

			if (num % 5 == 0 && num > 0) {

				count5++;

				num /= 5;
			}

		}

		int res = Math.min(count2, count5);

		System.out.println(res);

	}

}
