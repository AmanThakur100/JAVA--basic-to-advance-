package module_2;

public class abstract_class_final_class {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		AB obj = new AB();
		obj.display1();
		obj.display2();
		
		ABCDE obj1 = new ABCDE();
		obj1.display3();
	}
}

abstract class ABCD{
	int a = 10;
	abstract void display1();
	void display2() {
		System.out.println("Inside display2 method");
	}
}

class AB extends ABCD{
	void display1() {
		System.out.println("Inside the display1 method");
	}
}

final class ABCDE{
	void display3() {
		System.out.println("Inside display3 method");
	}
}

//final class is not made of inheritance