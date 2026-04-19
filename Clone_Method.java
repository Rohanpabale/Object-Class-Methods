package object_Class_Methods;

public class Clone_Method implements Cloneable {
	String carName = "Swift";

	public static void main(String[] args) throws CloneNotSupportedException {
		Clone_Method c = new Clone_Method();
		System.out.println("name acess by originsl object " + c.carName);

		Clone_Method c1 = (Clone_Method) c.clone();
		System.out.println("name acess by the cloneable object " + c1.carName);
		System.out.println(c.hashCode());
		System.out.println(c1.hashCode());
		// clonable objects and org objects hashcode is different
	}
}
