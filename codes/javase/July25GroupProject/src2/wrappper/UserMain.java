package wrappper;

public class UserMain {

	public static void main(String[] args) {
//		User u1 = new User("Mine", 13);
//		User u1 = new User("Mine", -13);
//		u1.name = "Xedice";
		
//		u1.surname = "Memmedova";
//		
//		System.out.println(u1.name());
//		System.out.println(u1.age());
//		System.out.println(User.surname);
		
		User u1 = new User();
		User u1_1 = new User();
		User u2 = new User("Nihad");
		User u3 = new User("Nigar", 20);
		
		System.out.println(u1.hashCode() + " " + u1_1.hashCode());
		System.out.println(u2.equals(u3));
		System.out.println(u2.toString());
	}

}
