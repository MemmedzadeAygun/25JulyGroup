package wrappper;

public class Student {

	String name;
	String surname;
	static Integer age;

	public Student(String name, String surname, Integer user_age) {
		this.name = name;
		this.surname = surname;
		age = user_age;
	}
	
	public Student(String name, String surname) {
		this.name = name;
		this.surname = surname;
	}
	
	

	@Override
	public String toString() {
		return "Student [name=" + name + ", surname=" + surname + ", age=" + age + "]";
	}

	public static void main(String[] args) {
		Student s1 = new Student("Umid", "Mahmudlu", 13);
		
//		System.out.println(s1.name);
//		System.out.println(s1.surname);
//		System.out.println(s1.age);
		
		System.out.println(s1);

	}
}
