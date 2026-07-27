import java.util.HashMap;

public class Demo_String8 {
    //Create and Print a perticular value in HashMap
	public static void main(String[] args) {
		HashMap<Integer, String> mp = new HashMap<Integer, String>();
		mp.put(1, "Bibek");
		mp.put(2, "Rakesh");
		mp.put(3, "Smartha");
		System.out.println(mp.get(2));
	}

}
