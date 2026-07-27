import java.util.HashMap;
import java.util.Map;

public class Demo_String10 {
    //Iterate using HashMap
	public static void main(String[] args) {
		HashMap<Integer, String> hm = new HashMap<>();
		hm.put(1, "Bibek");
		hm.put(2, "Rajesh");
		hm.put(3, "Rakesh");
		
		System.out.println(hm.remove(1));
		System.out.println("+++++++++++++");
		for(Map.Entry<Integer, String> ent : hm.entrySet())
		{
			System.out.println(ent.getKey()+" "+ent.getValue());
		}
		
	}

}
