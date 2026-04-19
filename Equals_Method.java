package object_Class_Methods;

public class Equals_Method {
	int id;
	String name;

	public Equals_Method(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public class Test {
		public static void main(String[] args) {
			Equals_Method e1 = new Equals_Method(101, "ram");
			Equals_Method e2 = new Equals_Method(101, "ram");
			Equals_Method e3 = e1;
			System.out.println(e1.equals(e2)); // false it checks reference comparison not the content comparision
			System.out.println(e1.equals(e3)); // true

			System.out.println(e1.name.equals(e2.name)); // true we uses string class equals()

			// object class eqauls() checks reference comparision while the string class
			// equal() overrides the equals() and it checks the content comparision
		}
	}
}
