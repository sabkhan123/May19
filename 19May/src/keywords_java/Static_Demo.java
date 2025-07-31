package keywords_java;

public class Static_Demo {
	
	static int a=10;								// Static variable
	
	int b=20;										// Non-Static variable
	
	static void m1() {
		System.out.println("The method is m1");		// Static method
	}
	
	void m2() {
		System.out.println("The method is m2");		// Non-Static method
	}

	public static void main(String[] args) {		// Main method
		
		System.out.println(a);
		m1();
		
		Static_Demo st= new Static_Demo();
		System.out.println(st.b);
		st.m2();
		
	}

}
