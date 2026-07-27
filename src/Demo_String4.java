
public class Demo_String4 {
    //Reverse a string in Java
	public static void main(String[] args) {
		String str = "BIBEK SAHOO";
		
		char[] ch = str.toCharArray();
		for(int i=ch.length-1;i>=0;i--)
		{
			System.out.print(ch[i]);
		}
		
	}

}
