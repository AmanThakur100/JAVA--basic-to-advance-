package module_2;

public class Interface {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		SampleClass2 obj = new SampleClass2();
		obj.display1();
		obj.display2();
		obj.display3();
		obj.display4();
	}
}

interface firstinterface{
	int a = 10;  //final,static,public
	void display1();  //public and abstract 
	public abstract void display2();
}

interface secondinterface{
	int b = 12;
	void display3();
	public abstract void display4();
}

class SampleClass2 implements firstinterface, secondinterface{
	public void display1() {
		System.out.println("a: "+a);
		System.out.println("Inside the display1 method");
	}
	public void display2() {
		System.out.println("Inside display2 method");
	}
	
	public void display3() {
		System.out.println("b: "+b);
		System.out.println("Inside display3 method");
	}
	public void display4() {
		System.out.println("Inside display4 method");
	}
}