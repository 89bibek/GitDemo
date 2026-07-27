
import java.util.*;

class Alpha {
	static void m1() {
	  System.out.println("m in m1 of Alpha");
	}
	void m2() {
		System.out.println("m in m2 of Alpha");
	}
}

class beta extends Alpha
{
   static void m1() {
	   System.out.println("m in m1 of beta");
   }	
   void m2() {
	   System.out.println("m in m2 of beta");
   }
   static {
	   System.out.println("m in static");
   }
   {
	   System.out.println("M in non-Static");
   }
}
public class Demo_String13 {
	
	public static void main(String args[])
	{
//		beta b = new beta();
//  	  b.m2();
//  	  b.m1();
  	  
  	Alpha a = new beta();
	  a.m2();
	  a.m1();
	}

}
