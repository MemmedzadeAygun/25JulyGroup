package method;

public class Methods {
	
//	public int doIt() {
//		int result = 2 * 2;
//		System.out.println(result);
//		return result;
//	}
	
	int topla(int a, int b) {
		return a + b;
	}

	public static void main(String[] args) {
//		Methods m = new Methods();
//		int r = m.doIt() + 10;
//		System.out.println(r);
		
		Methods m = new Methods();
		int topla = m.topla(2, 3);
		
		System.out.println(topla);
		
		int result = m.topla(4, 5) + m.topla(6, 8);
		System.out.println(result);
	}
}
