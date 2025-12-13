package module_7;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class maps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Map<String,Integer> n  = new HashMap<>();
//		n.put("One",1);
//		n.put("Two", 2);
//		n.put("Three", 3);
//		
//		if(!n.containsKey("Two")) {
//			n.put("Two", 23);
//		}
//		for(Map.Entry<String,Integer> e:n.entrySet()) {
//			System.out.println(e);
//			System.out.println(e.getValue());
//			System.out.println(e.getKey());
//		}
//		for(String key:n.keySet()) {
//			System.out.println(key);
//		}
//		System.out.println(n);
//		System.out.println(n.isEmpty());
		
		Map<String,Integer> num = new TreeMap<>();
		num.put("one", 1);
		num.put("four", 4);
		num.put("five", 5);
		num.put("three", 3);
		num.put("two", 2);
		
		num.remove("three");

		System.out.println(num);
	}

}
