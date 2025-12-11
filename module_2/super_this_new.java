package module_2;

public class super_this_new {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student obj = new student("Aman");
		obj.display();
		
		Dog obj1 = new Dog();
		obj1.sound();
		
		CarService am = new CarService("red");
		CarService am1 = new CarService("blue");

	}
}

// this keyword
class student{
	String name;
	student(String name){
		this.name = name;
	}
	
	void display() {
		System.out.println(this.name);
	}
}

// super keyword
class Animal{
	Animal(int a){
		System.out.println("Animal constructor is called: "+a);
	}
	boolean isItAnAnimal = true;
	void sound() {
		System.out.println("It is animal sound!");
	}
}
class Dog extends Animal{
	Dog(){
		super(1);
		System.out.println("Dog constructor is called");
	}
	boolean isItAnAnimal = false;
	void sound() {
		super.sound();
		System.out.println("It is dog sound! "+super.isItAnAnimal);
	}
}

//new
class CarService{
	String color;
	CarService(String color){
		this.color = color;
	}
}
