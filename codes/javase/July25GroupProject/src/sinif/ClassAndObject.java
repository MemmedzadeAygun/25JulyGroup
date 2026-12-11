package sinif;

public class ClassAndObject {

	public static void main(String[] args) {
		User user = new User("Xedice", "Novruzova", 13);
		
//		user.name = "Hesen";
//		user.surname = "Mememdov";
//		user.age = 24;
		
		System.out.println(user.name);
		System.out.println(user.surname);
		System.out.println(user.age);
		
		System.out.println("-------------------");
		
		User user2 = new User("Huseyn", "Memmedov");
		
		System.out.println(user2.name);
		System.out.println(user2.surname);
		System.out.println(user2.age);
		
	}

}
