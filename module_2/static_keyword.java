package module_2;

public class static_keyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		aa obj = new aa();
		aa obj1 = new aa();
		aa obj2 = new aa();
		
		obj.a = 11;
		
		System.out.println(obj.a); //11
		System.out.println(obj1.a);  //10
		System.out.println(obj2.a);  //10
		
		obj.b = 11;
		System.out.println(obj.b);
		System.out.println(obj1.b);
		System.out.println(obj2.b);
		
		System.out.println(aa.b);
		
		
		obj.display1();
		aa.display2();
	
		outerclass.innerclass obj3 = new outerclass.innerclass();
		obj3.display3();

	}

}

class aa{
	int a = 10;
	static int b = 10;
	
	void display1() {
		System.out.println("Inside display1");
	}
	static void display2() {
		System.out.println("Inside display2");
	}
}

class outerclass{
	static class innerclass{
		void display3() {
			System.out.println("Inside the display2: static class");
		}
	}
}