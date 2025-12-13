package module_7;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class hashsets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Integer> set = new HashSet<>();
		
		set.add(32);
		set.add(2);
		set.add(54);
		set.add(65);
		
		System.out.println(set);
		set.remove(54);
		System.out.print(set.contains(64));
		System.out.println(set.isEmpty());
		System.out.println(set.size());
		set.clear();
		System.out.println(set);
		
		Set<Integer> st = new LinkedHashSet<>();
		st.add(32);
		st.add(2);
		st.add(54);
		st.add(65);
		
		System.out.println(st);
		st.remove(54);
		System.out.print(st.contains(64));
		System.out.println(st.isEmpty());
		System.out.println(st.size());
		st.clear();
		System.out.println(st);
		
		Set<Integer> t = new TreeSet<>();  //put in set and sorted form
		t.add(32);
		t.add(2);
		t.add(54);
		t.add(21);
		System.out.println(t);
	}

}
