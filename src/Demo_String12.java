import java.util.HashMap;
import java.util.Map;

public class Demo_String12 {
    //Iterate using HashMap
	public static void main(String[] args) {
		
		String str = "java is a java";
        Map<String, Integer> mp = new HashMap<>();
        for(String wrd : str.split(" "))
        {
        	mp.put(wrd, mp.getOrDefault(wrd,0)+1);
        }
       System.out.println(mp);
        
    }
}


