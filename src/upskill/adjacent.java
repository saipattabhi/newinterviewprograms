package upskill;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class adjacent {

	public static String adj(String s) {

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char c : s.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);

		}

		PriorityQueue<Map.Entry<Character, Integer>> maxheap = new PriorityQueue<>(
				(a, b) -> b.getValue() - a.getValue());

		maxheap.addAll(map.entrySet());

		StringBuilder result = new StringBuilder();
		
		Map.Entry<Character,Integer> preEntry=null;
		
		while(!maxheap.isEmpty())
		{
			
		Map.Entry<Character, Integer> curEntry=maxheap.poll();
		
		result.append(curEntry.getKey());
		
		curEntry.setValue(curEntry.getValue()-1);
		
		
		if(preEntry!=null && preEntry.getValue()>0)
		{
			
	    maxheap.add(preEntry);
			
		}
		
		preEntry=curEntry;		
		}
		
		if(result.length()==s.length())
		{
			
			return result.toString();
		}
		else {
			
			return "impossible";
		}

	}
	
	
	
	public static void main(String[] args)
	{
		
		String input="aabac";
		
		System.out.println(adj(input));
	}
	
	
	
	

}
