package upskill;

import java.util.HashMap;
import java.util.Map;

public class duplicatestringandcountusingcollection {

	public static void main(String[] args) {

		String[] str = "sai pattabhi sai".split("\\s");

		Map<String, Integer> map = new HashMap<String, Integer>();

		for (String s : str) {

			map.put(s, map.getOrDefault(s, 0) + 1);

		}

		for (Map.Entry<String, Integer> entry : map.entrySet()) {

			if (entry.getValue() > 1) {

				System.out.println(entry.getKey() + ":" + entry.getValue());
			}

		}

	}

}
