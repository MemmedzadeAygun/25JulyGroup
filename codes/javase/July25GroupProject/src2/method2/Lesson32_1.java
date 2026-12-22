package method2;

import java.util.Random;
import java.util.Scanner;

public class Lesson32_1 {
	public static void main(String[] args) {
		
		Random random = new Random();
		int secretNumber = random.nextInt(50) + 1; //min = 1, max = 50
		
		boolean found = false;
		
		for (int i = 0; i < 5; i++) {
			Scanner sc = new Scanner(System.in);
			int userGues = sc.nextInt();
			
			if (userGues > secretNumber) {
				System.out.println("Daha kiçik bir ədəd yazın");
			}
			else if(userGues < secretNumber) {
				System.out.println("Daha boyuk bir ədəd yazın");
			}else {
				System.out.println("Təbriklər! Şanslı rəqəmi tapdınız!");
				found = true;
				break;
			}
		}
		
		if (found == false) {
			System.out.println("Uduzduz");
		}
	}
}
