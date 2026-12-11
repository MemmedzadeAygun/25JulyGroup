package package2;

import package1.User;
import sinif.Calculator;

public class Main {
	String text;
	
	public static void main(String[] args) {
		
		Calculator calc = new Calculator();
		
		
		User user = new User();
//		user = null;
		user.name = "Veli";
//		user.age = 12;
		
		int x;
		
//		ArrayList<String> arr = new ArrayList<String>();
//		HashMap<String, Integer> map = new HashMap<String, Integer>();
		
		System.out.println(Math.sqrt(25)); //java.lang
		
//		String var = ""; //String, Object, Math, System
		
//		int[] arr = {};
//		int arr2[] = new int[3]; 
//		int arr3[] = new int[] {12, 45}; 
		
		
		String s1 = "alma";
//		String s2  ="alma";
		String s2 = new String("alma").intern();
		
		System.out.println(s1 == s2);
		

		
		
	}
}
