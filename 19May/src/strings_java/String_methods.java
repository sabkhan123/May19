package strings_java;

public class String_methods {

	public static void main(String[] args) {
		
		String s1 = "   Hi all   welcome to the  ";
		String s2 = "Automation class";
		
		System.out.println(s1.length());
		
		System.out.println(s1.toUpperCase());
		
		System.out.println(s1.toLowerCase());
		
		//System.out.println(s1+" "+s2);
		System.out.println(s1+s2);
		
		System.out.println(s1.concat("").concat(s2));
		
		System.out.println(s1.charAt(7));
		
		System.out.println(s2.contains("class"));
		System.out.println(s2.contains("class "));
		
		System.out.println(s1.trim());

	}

}
