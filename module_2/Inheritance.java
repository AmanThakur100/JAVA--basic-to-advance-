package module_2;

public class Inheritance {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		ChildClass obj = new ChildClass();
		obj.display1();
		obj.display2();
	}

}

class SuperClass{
	int a = 10;
	void display1() {
		System.out.println("Inside display1 method");
	}
}

class ChildClass extends SuperClass{
	int b = 12;
	void display2() {
		display1();
		System.out.println("a: "+a);
		System.out.println("Inside display2 method");
	}
}
