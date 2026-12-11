package method;

public class HendesiFiqurlar {
	
	public static int calcSquarePerimeter(int a) {
		return 4 * a;
	}
	
	public int calcSquareArea() {
		int calcSquarePerimeter = calcSquarePerimeter(5);
		int side = calcSquarePerimeter / 4;
		return side * side;
	}
	
	public static void main(String[] args) {
		HendesiFiqurlar hf = new HendesiFiqurlar();
		System.out.println(hf.calcSquareArea());
	}
}
