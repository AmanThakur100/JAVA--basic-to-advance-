package module_2;

class Bird{
	void speak() {
		System.out.println("Tweet Tweet");
	}
	
	void speak(java.lang.String string) {
		System.out.println("Tweet Tweet Tweet Tweet");
	}
}

class Koel extends Bird{
	void speak() {
		System.out.println("koo koo");
	}
}

public class Polymorphism {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		Koel obj = new Koel();
		obj.speak("HELLO");
		Bird obj1 = new Koel();
		obj1.speak();
	}

}
