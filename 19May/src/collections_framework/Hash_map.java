package collections_framework;

import java.util.HashMap;

public class Hash_map {

	public static void main(String[] args) {
		
		HashMap<Integer,String> hm = new HashMap<Integer, String> ();
		hm.put(0, "hi");
		hm.put(1, "all");
		hm.put(2, "good");
		hm.put(3, "morning");
		hm.put(4, "to");
		hm.put(5, "class");
		
		System.out.println(hm);
		
		System.out.println(hm.get(5));
		System.out.println(hm.get(1));
		hm.remove(0);
		
		System.out.println(hm);
		
	}

}
