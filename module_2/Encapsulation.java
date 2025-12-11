package module_2;

class MyData{
	private java.lang.String name = "aman";
	public int salary = 12000;
	
	public java.lang.String getName(){
		return "Mr. " + name;
	}
	
	public void setName(java.lang.String string) {
		this.name = string;
	}
}

public class Encapsulation {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		MyData obj = new MyData();
		System.out.println(obj.salary);
//		System.out.println(obj.name); not able to access
		System.out.println(obj.getName());
		
		obj.setName("mayank");
		System.out.println(obj.getName());
	}

}
