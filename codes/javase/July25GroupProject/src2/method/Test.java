package method;

public class Test {
	
	int var1;
	String var2;
	
	//passbyvalue - kopyalama var primitiv tipler
	//passbyReference - kopyalama yoxdur
	
	public static void main(String[] args) {
		Test test = new Test();
		
		test.var1 = 123;
		test.var2 = "Hello";
		
		int value = 5; //original value
		
		int copyValue = test.change(value); //5 - copy value
		
		System.out.println(value);
		//5
		
		System.out.println(copyValue);
		
		System.out.println(test.var1 + " " + test.var2);
		
		test.show(test);
		
		System.out.println(test.var1 + " " + test.var2);
	}
	
	public int change(int a) {
		return a + 10;
	}
	
	
	public void show(Test obj) {
		obj.var1 = 45;
		obj.var2 = "Salam";
	}
}
