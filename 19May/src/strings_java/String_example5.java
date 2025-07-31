package strings_java;

public class String_example5 {

	public static void main(String[] args) {
		
		String s1 = "Chess";
		String s2 = new String ("chess");
		
		if(s1.equals(s2)) {
			System.out.println("Data is same");
		}else {
			System.out.println("Data is different");
		}

	}

}
