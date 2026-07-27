
public class Demo_String5 {
    //Find consonent , Vowel in a string in Java
	public static void main(String[] args) {
		String str = "BIBEK SAHOO";
		int vowel=0;
		int consnt=0;
		char[] ch = str.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i] == 'A' || ch[i] == 'E' || ch[i] == 'I' || ch[i] == 'O' || ch[i] == 'U')
			{
				vowel++;	
			}
			else
			{
				consnt++;
			}
			
		}
		System.out.println("Vowels : "+vowel+"\t"+"Consonent : "+consnt);
	}

}
