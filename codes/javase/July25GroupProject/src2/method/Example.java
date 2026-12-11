package method;

public class Example {
	
	public static void say(int n) {
		
		if (n == 0) {
			return;
		}
		
		System.out.println(n); //5
		
		say(n - 1); //4 3 2 1  -1 -2 -3 -4.... say(4) say(3) say(2) say(1) 
		
		System.out.println("--------------------");
		
		System.out.println(n);
	}
	
	public static void count(int n) {
		
		if (n > 5) {
			return;
		}
		
		System.out.println(n); //1
		
		count(n + 1); //2 3 4 ......
	}
	
//n! = 5! = 5 * 4 * 3 * 2 * 1 = 120
	
	public static void main(String[] args) {
		
		Example example = new Example();
//		example.say(5); 
//		say(5)
		
//		count(1);
		
		int faktorial = example.faktorial(5);
		System.out.println(faktorial);
	}
	
	static int  faktorial(int number) {
		
		if (number == 0) {
			return 1;
		}
		
		return number * faktorial(number - 1);
	}
	
//	int faktorial(int number) {
//		int hasil = 1;
//		
//		while(number > 0) {
//			hasil = hasil * number;
//			number--;
//		}
//		
//		return hasil;
//	}
}
