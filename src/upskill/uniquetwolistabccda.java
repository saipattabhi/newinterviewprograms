package upskill;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class uniquetwolistabccda {

	public static void main(String[] args) {

		List<String> list1 = Arrays.asList("a", "b", "c");

		List<String> list2 = Arrays.asList("c", "d", "e");

		Set<String> set = new LinkedHashSet<>();

		for (String s : list1) {

			if (!list2.contains(s)) {

				set.add(s);
			}
		}

		for (String s2 : list2) {

			if (!list1.contains(s2)) {
				set.add(s2);
			}

		}
		
		
		for(String s3:set)
		{
			System.out.println(s3);
		}

	}

}
