package upskill;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class uniquecharcountindexinstring {
	
	
	public static void main(String[] args)
	{
		
	String str="pattabhi";
	
	Map<Character, List<Integer>> map=new LinkedHashMap<>();
	
	for(int i=0;i<str.length();i++)
	{
		
	char c=str.charAt(i);
	
	map.putIfAbsent(c, new ArrayList<>());
	
	map.get(c).add(i);
		
	}
	
	
	for(Map.Entry<Character, List<Integer>> entry:map.entrySet())
	{
		
	if(entry.getValue().size()==1)
	{
		
	System.out.println(entry.getKey()+"count->"+entry.getValue().size()+"index->"+entry.getValue());
		
	}
		
		
	}
		
		
	}
	
	

}
