package object_Class_Methods;

class Student1 {
	int id;
	String name;

}

public class To_String_Method {
	public static void main(String[] args) {
		Student1 s1 = new Student1();
		s1.id = 101;
		s1.name = "ram";
		// without overriding toString()
		System.out.println(s1); // by default toString() is called
		System.out.println(s1.toString()); // same
	}
}
