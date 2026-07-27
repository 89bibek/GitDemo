
public class Demo_String6 {
    //Remove duplicate characters in Java
	public static void main(String[] args) {
		String str = "BIBEK";
		String st[] = str.trim().split(" ");
		int i=0 , k=0;
		char[] ch = str.toCharArray();
		for(i=0;i<ch.length;i++)
		{
			for(k=i+1;k<ch.length;k++)
			{
				if(ch[i] != ch[k])
				{
					
					
				}
			}
			System.out.println(ch[k]+" ");
		}
		
	}

}
