package wrappper;

public record User(String name, int age) { // canonical construktor

	static String surname;
	
	public String surname() {
		return surname;
	}

//	public String name() {
//		return name;
//	}

//	public User(String name, int age) { //long construktor
//		if (age < 0) {
//			throw new IllegalArgumentException("Age must not be less than 0");
//		}
//
//		this.name = name;
//		this.age = age;
//	}
	
	public User { //compact construktor
		if (age < 0) {
			throw new IllegalArgumentException("Age must not be less than 0");
		}
		
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Name must not be null");
		}
		
		name = name.toUpperCase();
	}
	
	public User() { //parametrsiz konstruktor
		this("Mehemmed", 11);
	}
	
	public User(String name) {
		this(name, 12);
	}
}
