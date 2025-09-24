
public class reversestring {

	public static void main(String[]args)
	{
		String s="hello";
		int f=0;
		int l=s.length()-1;
		String first="";
		String last="";
		 while(f<=l)
		 {
			 if(f==1)
			 {
				 first=s.charAt(f)+first;
			 }
			 else
			 {
				 first = s.charAt(f)+first;
				 last=last+s.charAt(l);
				 
			 }
			 
			 f++;
			 l--;
			 
		 }
		 
		System.out.println(last+first);
	}
	
}
