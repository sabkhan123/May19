package keywords_java;

public class ThisDemo {
	
	int a = 10;								// Class
	
	public void getdata() {
		int a = 20;							// Local		
		System.out.println(a);
		System.out.println(this.a);
	}
	
	// this refers to current object ; 

	public static void main(String[] args) {
		
		ThisDemo dem = new ThisDemo();
		dem.getdata();

	}

}
