package object_Class_Methods;

import java.util.Objects;

public class Equals_Method_Override {

	int id;
	String name;

	public Equals_Method_Override(int id, String name) {
		super();
		this.id = id;
		this.name = name;

	}
	// here we override the hashCode() and equals()

	// relation between hashcode() and equals()----> if two objcets are Equals by
	// the equals() so its hashCode is must be same
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Equals_Method_Override other = (Equals_Method_Override) obj;
		return id == other.id && Objects.equals(name, other.name);
	}

	public class Test {
		public static void main(String[] args) {
			Equals_Method e1 = new Equals_Method(101, "ram");
			Equals_Method e2 = new Equals_Method(101, "ram");
			Equals_Method e3 = e1;
			System.out.println(e1.equals(e2)); // true bcz we override the equals method
			System.out.println(e1.equals(e3)); // true
		}
	}
}