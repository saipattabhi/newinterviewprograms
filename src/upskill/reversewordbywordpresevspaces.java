package upskill;

public class reversewordbywordpresevspaces {
	

	public static void main(String[] args)
	{
		
		
		String str="saipattabhi        ramayya";
		
		String word[]=str.trim().split("\\s");
		
		int index=word.length-1;
		
		String temp="";
		
		StringBuilder result=new StringBuilder();
		
		
		for(int i=0;i<str.length();i++)
		{
			
			char c=str.charAt(i);
			
			if(c!=' ')
			{
				
				temp+=c;
			}
			else {
				
				if(!temp.isEmpty())
				{
					
					result.append(word[index--]);
				}
				
				
				result.append(c);
			}
			
		}
		
		
		
		if(!temp.isEmpty())
		{
			
			result.append(word[index]);
			
		}
		
		System.out.println(result.toString());
		
	}
	
	
	
	
	
	
}
