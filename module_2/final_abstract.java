package module_2;

public class final_abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		y obj = new y();
		obj.display();
	}
}

abstract class x{
	abstract void display();
	void display2() {
		System.out.println("hello ji");
	}
}

class y extends x{
	void display() {
		System.out.println("aman thakur");
	}
}

//100% abstract class is interface
interface interface1{
	abstract void display1();
	abstract void display2();
}
class z implements interface1{
	public void display1() {
		
	}
	public void display2() {
		
	}
}

//final keyword cannot be inheritance
final class class1{
	public void display1() {
		System.out.println("final class");
	}
}
