package module_7;

import java.util.ArrayList;
import java.util.Iterator;

public class collection_fame_arraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> student = new ArrayList<>();
		student.add("aman");
		student.add("mayank");
		
		System.out.println(student);
		
		ArrayList<Integer> s = new ArrayList<>();
		s.add(1);
		s.add(2);
		s.add(3);
		
		s.add(1,234);
		System.out.println(s);
		
		
		ArrayList<Integer> s1 = new ArrayList<>();
		s1.add(222);
		s1.addAll(s);
		System.out.println(s1);
		System.out.println(s1.get(1));
		s1.remove(0);//index
		s1.remove(Integer.valueOf(1));
		System.out.println(s1);
		s1.clear();
		
		s.set(2, 100);
		System.out.println(s.contains(100));
		
		for(int i=0;i<s.size();i++) {
			System.out.println("the element is "+s.get(i));
		}
		
		for(Integer element:s) {
			System.out.println(element);
		}
		
		Iterator<Integer> it = s.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}

}
