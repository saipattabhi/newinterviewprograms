package upskill;

public class rotatearraybyposition {
	
	
	public static void main(String[] args)
	{
		
		
		int a[]= {12,56,96,87,36};
		
		int k=2;
		
		int n=a.length;
		
		int rot[]=new int[n];
		
		
		for(int i=0;i<a.length;i++)
		{
			
			rot[i]=a[(i+k)%n];
			
		}
		
		
		for(int num:rot)
		{
			
			System.out.println(num);
		}
		
		
	}
	

}
