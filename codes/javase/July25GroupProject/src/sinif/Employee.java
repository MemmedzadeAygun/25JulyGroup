package sinif;

public class Employee {

	String name; //	field, instance variable
	String surname;
	double salary;
	int age;
	double tax;
	
	public Employee(){
		name = "Ali";
		surname = "Qedimov";
		age = 14;
		salary = 3000;
	}
	
	
	void introduce() {
		System.out.println(name);
		System.out.println(surname);
		System.out.println(salary);
		System.out.println(age);
		System.out.println(tax);
	}
	
	
	public static void main(String[] args) {
//		int a = 12;
//		Employee e1 = new Employee();
//		e1.name = "Ehmed";
//		e1.surname = "Memmedov";
//		e1.age = 23;
//		e1.salary = 1200;
//		e1.introduce();
//		
//		System.out.println("----------------------");
		
		Employee e2 = new Employee();
//		e2.name = "Xedice";
//		e2.surname = "Novrozova";
//		e2.introduce();
		
		Employee e3 = new Employee();
		e3 = null;
		e3.name = "Nermin";
		
		System.out.println(e3);
		System.out.println(e3.name);
	}
}
