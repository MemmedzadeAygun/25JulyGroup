package method;

public class Lesson30 {
	
	static String subject; //null
	boolean isActive; //false
	
	public static void main(String[] args) {
		Lesson30 obj = new Lesson30();
		
//		obj.subject = "Java";
		subject = "Java";
		Lesson30.subject = "HTML";
		obj.isActive = true;
		
		
//		System.out.println(obj.subject + " " + obj.isActive);
		System.out.println(subject + " " + obj.isActive);
		
		show();
	}
	
	public static void show() {
		Lesson30 o = new Lesson30();
		o.isActive = true;
		subject = "CSS";
		
		System.out.println(o.isActive + " " + subject);
	}
}
