package module_2;

public class overloading_overriding {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		CC2 obj = new CC2();
		obj.display1();
		obj.display2();
	}
}

class CC1{
	int a = 11;
	void display1() {
		System.out.println("Inside display1 method of C1 class");
	}
	void display1(int a) {
		System.out.println("Inside display1 method of C1 class");
	}
	void display1(int a,int b) {
		System.out.println("Inside display1 method of C1 class");
	}
}

class CC2 extends CC1{
	int b = 12;
	
	@Override
	void display1() {
		System.out.println("Inside display1 method of C2 class");
	}
	void display2() {
		System.out.println("Inside display2 method of C2 class");
	}
}
