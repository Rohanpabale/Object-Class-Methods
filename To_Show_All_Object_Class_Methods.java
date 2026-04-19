package object_Class_Methods;

// printing all the object class methods
import java.lang.reflect.Method;

public class To_Show_All_Object_Class_Methods {
	public static void main(String[] args) {
		Object obj = new Object(); // predifined parent class of every java class
		Method[] x = obj.getClass().getDeclaredMethods(); // getDeclareMethods() returns something
		for (Method methods : x) {
			System.out.println(methods.getName());
		}
	}
}
