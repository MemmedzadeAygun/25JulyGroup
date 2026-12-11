package sinif;

public class Calculator {

	static int number1;
	static int number2;
	static public int number;
	
	//metodlar 4 modifikator ola biler
	
	//metodlar 2 qrupa bolunur - parametrli, parametrsiz
	
	public void calculateSum() {
		System.out.println(this.number1 + this.number2);
	}
	
	public void calculateSum(int a, int b) {
		System.out.println(a + b);
	}
	
	private static void showInfos() {
		System.out.println(number1 + " " + number2);
	}
	
	public void daireSahesi(double radius) {
		double sahe = 3.14159 * radius * radius;

		System.out.println(sahe);
		
	}
	
	public static void main(String[] args) {
		
		Calculator calc = new Calculator();
		calc.number1 = 3;
		calc.number2 = 6;
		
		calc.showInfos();
		
		calc.calculateSum();
//		calc.calculateSum();
//		calc.calculateSum();
//		calc.calculateSum();
//		calc.calculateSum();
		
		calc.calculateSum(6, 8);
		calc.calculateSum(12, 3);
		
		Calculator.showInfos();
		
		calc.showInfos();
		
		calc.daireSahesi(2);
		calc.daireSahesi(5);
		calc.daireSahesi(15);
		
		
	}
}
