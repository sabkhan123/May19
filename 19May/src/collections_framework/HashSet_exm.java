package collections_framework;

import java.util.HashSet;

public class HashSet_exm {

	public static void main(String[] args) {
		
		HashSet<String> hs = new HashSet<String>();
		
		hs.add("india");
		hs.add("uk");
		hs.add("usa");
		hs.add("japan");
		hs.add("iran");
		
		
		hs.remove("japan");
		hs.add("germany");
		System.out.println(hs.size());
		
		System.out.println(hs);

	}

}
