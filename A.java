package object_Class_Methods;

// to print all the class methods
import java.lang.reflect.Method;

public class A {
	void m1() {

	}

	void m2() {

	}

	void m3() {

	}

	public static void main(String[] args) {
		A a = new A();
		Method[] x = a.getClass().getDeclaredMethods();
		for (Method methods : x) {
			System.out.println(methods.getName());
		}
	}
}
