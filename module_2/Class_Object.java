package module_2;

public class Class_Object {
	public static void main(Stringing[] args) {
		ABC obj = new ABC();
		obj.display1();
		obj.display2();
		System.out.println(obj.a);
		System.out.println("Done");
		obj = null;
	}
}

class ABC{
	int a = 10;
	void display1() {
		System.out.println("Inside display1 method");
	}
	
	void display2() {
		System.out.println("Inside display2 method");
	}
}
