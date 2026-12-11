package sinif;

public class User {

	String name;
	String surname;
	int age;
	
	public User() {
		System.out.println("Proqram basladi..");
		name = "Eli";
		surname = "Qedimov";
		age = 13;
	}
	
	public User(String name, String surname, int age) {
		this.name = name;
		this.surname = surname;
		this.age = age;
	}
	
	public User(String name, String surname) {
		this.name = name;
		this.surname = surname;
	}
	
	public User(String name) {
		this.name = name;
	}
	
}
