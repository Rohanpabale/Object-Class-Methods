package object_Class_Methods;

// hashCode() Method
class Employee {
	int id;
	String name;
}

public class HashCodeMethod {
	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println(e.hashCode()); // printing the memory adress

		Employee e1 = new Employee();
		System.out.println(e1.hashCode());
	}
}
