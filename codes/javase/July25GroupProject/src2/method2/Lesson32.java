package method2;

import java.util.Random;
import java.util.Scanner;

public class Lesson32 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int nextInt = sc.nextInt();
		String nextLine = sc.nextLine();
		
		Random r = new Random(50);
//		Random r2 = new Random(40);
		
		System.out.println(r.nextInt(10));
		System.out.println(r.nextInt(10));
//		System.out.println(r2.nextInt(10));
		
		
//		Random random = new Random();
		
//		int nextInt = random.nextInt();
//		System.out.println(nextInt);
//		//int - 4  bayt = 32 bit = 2 ^ 32 = 2 ^ 16 * 2^ 16
//		
//		int nextInt2 = random.nextInt(100); //0 .. 99
//		System.out.println(nextInt2);
//		
//		//random.nextInt(20) 0 ... 19
//		int nextInt3 = random.nextInt(20) + 1; // 1 ... 20
//		System.out.println(nextInt3); 
//		
//		double nextDouble = random.nextDouble();
//		System.out.println(nextDouble);
//		
//		boolean nextBoolean = random.nextBoolean();
//		System.out.println(nextBoolean);
//		
//		random.nextLong(); //8bayt = 64 bit = 2 ^ 64
		
		
//		int min = 7;
//		int max = 21;
//		int value = random.nextInt(max - min + 1) + min; //nextInt(15) 0 ... 14 min = 0, max = 14
//		//7.. 21
//		System.out.println(value);
		
		

	}
}
