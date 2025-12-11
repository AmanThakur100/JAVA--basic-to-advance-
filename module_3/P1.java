//package module_3 is connected to module_4 for access specifier of class and variable

package module_3;


public class P1 {
	static int a = 11;
	static private int b = 12;
	static protected int c = 13;
	static public int d = 14;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildInP1 obj = new ChildInP1();
		obj.display1();
		
		System.out.println(obj.a);
//		System.out.println(obj.b); private
		System.out.println(obj.c);
		System.out.println(obj.d);
	}
}

class ChildInP1{
	int a = 11;
	private int b = 12;
	protected int c = 13;
	public int d = 14;
	
	void display1() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}
}

class Child2InP1 extends ChildInP1 {
	void display2() {
		display1();
		System.out.println(a);
//		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}
}