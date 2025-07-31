package collections_framework;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList_exm {

	public static void main(String[] args) {
		
		ArrayList al = new ArrayList();
		
		al.add(10);
		al.add(10.23f);
		al.add('a');
		al.add("salim");
		al.add(10);
		al.add(50);
		
		
//	al.remove(Integer.valueOf(10));
	
//	System.out.println(al);
//	System.out.println(al.contains(10));
//		System.out.println(al.size());
	
	
//	Iterating Arraylist
	
	for (int i=0; i<al.size();i++) {
		System.out.println(al.get(i));
	}
	
//	Using iterator
	
	Iterator itr = al.iterator();
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}
	

	}

}
