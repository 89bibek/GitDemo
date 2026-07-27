import java.util.HashMap;
import java.util.Map;

public class Demo_String11 {
    //Iterate using HashMap
	public static void main(String[] args) {
		
		String str = "java";
        Map<Character, Integer> mp = new HashMap<>();

        // Convert string to char array and iterate
        for (char c : str.toCharArray()) {
            // Get current count or 0 if character isn't in map, then add 1
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        // Print results
        System.out.println("Character Frequencies: " + mp);
    }
	}


