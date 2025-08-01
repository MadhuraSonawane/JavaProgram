package GeneralProgram;

public class Constructor {

	String name;
     int id;

	Constructor() {
        this.name = "madhura";
		this.id = 123;
		System.out.println(name);
		System.out.println(id);
	}

	Constructor(String name, int id) {

		System.out.println(name);
		System.out.println(id);
	}

	Constructor(String name, int id, int age) {

		System.out.println(name);
        System.out.println(id);
        System.out.println(age);

	}

	static {
       System.out.println("i am static block");

	}

	public static void main(String[] args) {

		Constructor con = new Constructor();
        Constructor con1 = new Constructor("mady", 23, 45);
	
	}

}
