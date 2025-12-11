 package module_2;
 import java.util.*;

public class Constructors {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		CCC1 obj1 = new CCC1();
		System.out.println(obj1.a);
		
		CCC1 obj2 = new CCC1(12);
		System.out.println(obj2.a);
		
		CCC1 obj3 = new CCC1(obj2);
		System.out.println(obj3.a);
		
//		CCC1 obj4 = new CCC1("Hello"); cannot access the private constructor
		obj3.display();
	}
}

class CCC1{
	int a;
	CCC1(){
		a = 10;
	}
	CCC1(int a){
		this.a = this.a+a;
	}
	CCC1(CCC1 ref){
		this.a = ref.a;
	}
	@SuppressWarnings("unused")
	private CCC1(Stringing s) {
		System.out.println(s);
	}
	void display() {
		CCC1 obj11 = new CCC1(23);
	}
}