package strings_java;

public class String_example4 {

	public static void main(String[] args) {


		String s1 = "Chess";
		String s2 = new String ("Chess");
		
		if(s1==s2) {
			System.out.println("Address is same");
		}else {
			System.out.println("Address is different");
		}
		
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));

	}

}
