package method2;

public class Lesson31 {
	
	 int value;
	
	{
		System.out.println("Obyekt yarandi...");
	}
	
	static {
//		value = 12;
		System.out.println("Static2...");
	}
	
//	static {
//		System.out.println("Static kod bloku ise dusdu...");
//	}
	
	
	public Lesson31() {
		System.out.println("Konstruktor ise dusdu...");
	}
	
	public static void main(String[] args) {

//		Lesson31 o = new Lesson31();
//		Lesson31 o1 = new Lesson31();
//		Lesson31 o2 = new Lesson31();
//		Lesson31 o3 = new Lesson31();
		
		int abs = Math.abs(-12); //12
		System.out.println(abs);
		
		double sqrt = Math.sqrt(36);
		System.out.println(sqrt);
		
		double cbrt = Math.cbrt(27);
		System.out.println(cbrt);
		
		double pow = Math.pow(3, 3);
		System.out.println(pow);
		
		double pi = Math.PI;
		System.out.println(pi);
		
		long round = Math.round(12.65);
		System.out.println(round);
		
		double floor = Math.floor(12.56);
		System.out.println(floor);
		
		double ceil = Math.ceil(12.34);
		System.out.println(ceil);
		
		int min = Math.min(12, 3);
		System.out.println(min);
		
		int max = Math.max(23, 34);
		System.out.println(max);
		
		double random = Math.random();
		System.out.println(random);
		
		double r = (Math.random() * 20) + 1;
		System.out.println(r); //1 ... 20
	}
}
