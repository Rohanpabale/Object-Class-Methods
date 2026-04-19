package object_Class_Methods;

import java.util.Scanner;

//getClass method
class Student {
	int id;
	String name;
}

public class Get_Class_Method {
	public static void main(String[] args) {
		Student s = new Student();
		// using getClass() we can find the class info
		System.out.println(s.getClass()); // class Object_Class_Methods.Student

		System.out.println(s.getClass().getName()); // Object_Class_Methods.Student

		Get_Class_Method m = new Get_Class_Method();
		System.out.println(m.getClass().getName()); // Object_Class_Methods.Main

		Scanner sc = new Scanner(System.in);
		System.out.println(sc.getClass().getName());
	}
}
